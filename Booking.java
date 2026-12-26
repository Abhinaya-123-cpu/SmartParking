package com.smartparking;

import java.time.LocalDateTime;

public class Booking {
    private final int id;
    private final String customerName, vehicleNumber, slotNumber, status;
    private final LocalDateTime startTime, endTime;

    public Booking(int id, String customerName, String vehicleNumber, String slotNumber,
                   LocalDateTime startTime, LocalDateTime endTime, String status) {
        this.id=id; this.customerName=customerName; this.vehicleNumber=vehicleNumber;
        this.slotNumber=slotNumber; this.startTime=startTime; this.endTime=endTime; this.status=status;
    }
    public int getId(){ return id; }
    public String getCustomerName(){ return customerName; }
    public String getVehicleNumber(){ return vehicleNumber; }
    public String getSlotNumber(){ return slotNumber; }
    public LocalDateTime getStartTime(){ return startTime; }
    public LocalDateTime getEndTime(){ return endTime; }
    public String getStatus(){ return status; }
}
