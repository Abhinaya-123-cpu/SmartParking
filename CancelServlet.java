package com.smartparking;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/cancel")
public class CancelServlet extends HttpServlet {
    private final ParkingDAO dao = new ParkingDAO();

    @Override protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int bookingId=Integer.parseInt(request.getParameter("bookingId"));
            dao.cancelBooking(bookingId);
            response.sendRedirect(request.getContextPath()+"/?message=Booking+cancelled");
        } catch(IllegalArgumentException | SQLException ex) {
            response.sendRedirect(request.getContextPath()+"/?error="+java.net.URLEncoder.encode(ex.getMessage(),
                java.nio.charset.StandardCharsets.UTF_8));
        }
    }
}
