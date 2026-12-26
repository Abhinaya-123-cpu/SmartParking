package com.smartparking;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDateTime;
import java.sql.SQLException;

@WebServlet("/book")
public class BookServlet extends HttpServlet {
    private final ParkingDAO dao = new ParkingDAO();

    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String name=request.getParameter("customerName");
            String vehicle=request.getParameter("vehicleNumber");
            int slotId=Integer.parseInt(request.getParameter("slotId"));
            LocalDateTime start=LocalDateTime.parse(request.getParameter("startTime"));
            LocalDateTime end=LocalDateTime.parse(request.getParameter("endTime"));
            if(name==null || name.isBlank() || vehicle==null || vehicle.isBlank())
                throw new IllegalArgumentException("Please enter your name and vehicle number.");
            if(!end.isAfter(start)) throw new IllegalArgumentException("End time must be after start time.");
            dao.bookSlot(slotId,name.trim(),vehicle.trim().toUpperCase(),start,end);
            response.sendRedirect(request.getContextPath()+"/?message=Booking+confirmed");
        } catch(IllegalArgumentException | SQLException ex) {
            response.sendRedirect(request.getContextPath()+"/?error="+java.net.URLEncoder.encode(ex.getMessage(),
                java.nio.charset.StandardCharsets.UTF_8));
        }
    }
}
