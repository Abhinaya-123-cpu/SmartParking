package com.smartparking;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("")
public class HomeServlet extends HttpServlet {
    private final ParkingDAO dao = new ParkingDAO();

    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("slots", dao.getAllSlots());
            request.setAttribute("bookings", dao.getRecentBookings());
            request.getRequestDispatcher("/WEB-INF/views/index.jsp").forward(request,response);
        } catch(SQLException ex) {
            throw new ServletException("Could not load parking data. Check MySQL configuration.",ex);
        }
    }
}
