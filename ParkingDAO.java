package com.smartparking;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ParkingDAO {
    public List<Slot> getAllSlots() throws SQLException {
        List<Slot> slots = new ArrayList<>();
        String sql = "SELECT id, slot_number, location, status FROM parking_slots ORDER BY id";
        try (Connection con=DB.getConnection(); PreparedStatement ps=con.prepareStatement(sql);
             ResultSet rs=ps.executeQuery()) {
            while(rs.next()) slots.add(new Slot(rs.getInt("id"), rs.getString("slot_number"),
                rs.getString("location"), rs.getString("status")));
        }
        return slots;
    }

    public List<Booking> getRecentBookings() throws SQLException {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT b.id,b.customer_name,b.vehicle_number,s.slot_number,b.start_time,b.end_time,b.status " +
                     "FROM bookings b JOIN parking_slots s ON b.slot_id=s.id ORDER BY b.id DESC";
        try (Connection con=DB.getConnection(); PreparedStatement ps=con.prepareStatement(sql);
             ResultSet rs=ps.executeQuery()) {
            while(rs.next()) bookings.add(new Booking(rs.getInt("id"),rs.getString("customer_name"),
                rs.getString("vehicle_number"),rs.getString("slot_number"),
                rs.getTimestamp("start_time").toLocalDateTime(),
                rs.getTimestamp("end_time").toLocalDateTime(),rs.getString("status")));
        }
        return bookings;
    }

    // A transaction and row lock prevent two users booking the same currently available slot.
    public void bookSlot(int slotId, String name, String vehicle, LocalDateTime start,
                         LocalDateTime end) throws SQLException {
        String check = "SELECT status FROM parking_slots WHERE id=? FOR UPDATE";
        String insert = "INSERT INTO bookings(slot_id,customer_name,vehicle_number,start_time,end_time,status) " +
                        "VALUES(?,?,?,?,?,'BOOKED')";
        String update = "UPDATE parking_slots SET status='OCCUPIED' WHERE id=?";
        try (Connection con=DB.getConnection()) {
            con.setAutoCommit(false);
            try {
                String status;
                try (PreparedStatement ps=con.prepareStatement(check)) {
                    ps.setInt(1,slotId);
                    try (ResultSet rs=ps.executeQuery()) {
                        if(!rs.next()) throw new SQLException("Parking slot not found.");
                        status=rs.getString("status");
                    }
                }
                if(!"AVAILABLE".equals(status)) throw new SQLException("This slot is not available.");
                try (PreparedStatement ps=con.prepareStatement(insert)) {
                    ps.setInt(1,slotId); ps.setString(2,name); ps.setString(3,vehicle);
                    ps.setTimestamp(4,Timestamp.valueOf(start)); ps.setTimestamp(5,Timestamp.valueOf(end));
                    ps.executeUpdate();
                }
                try (PreparedStatement ps=con.prepareStatement(update)) {
                    ps.setInt(1,slotId); ps.executeUpdate();
                }
                con.commit();
            } catch (SQLException ex) {
                con.rollback();
                throw ex;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public void cancelBooking(int bookingId) throws SQLException {
        String find = "SELECT slot_id FROM bookings WHERE id=? AND status='BOOKED' FOR UPDATE";
        String cancel = "UPDATE bookings SET status='CANCELLED' WHERE id=?";
        String freeSlot = "UPDATE parking_slots SET status='AVAILABLE' WHERE id=?";
        try (Connection con=DB.getConnection()) {
            con.setAutoCommit(false);
            try {
                int slotId;
                try (PreparedStatement ps=con.prepareStatement(find)) {
                    ps.setInt(1,bookingId);
                    try (ResultSet rs=ps.executeQuery()) {
                        if(!rs.next()) throw new SQLException("Active booking not found.");
                        slotId=rs.getInt("slot_id");
                    }
                }
                try (PreparedStatement ps=con.prepareStatement(cancel)) {
                    ps.setInt(1,bookingId); ps.executeUpdate();
                }
                try (PreparedStatement ps=con.prepareStatement(freeSlot)) {
                    ps.setInt(1,slotId); ps.executeUpdate();
                }
                con.commit();
            } catch(SQLException ex) {
                con.rollback(); throw ex;
            } finally { con.setAutoCommit(true); }
        }
    }
}
