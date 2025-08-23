package com.hospital.web;

import java.io.*;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.hospital.db.ConnectionProvider;

import java.sql.*;

@WebServlet("/AddAppointmentServlet")
public class AddAppointmentServlet extends HttpServlet {
    /**
	 * 
	 */
private static final long serialVersionUID = 1L;
//	private static final String DB_URL = "jdbc:mysql://localhost:3306/hospitaldb";
//    private static final String DB_USER = "root";  // change if needed
//    private static final String DB_PASS = "admin";  // change if needed

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String name = request.getParameter("patient_name");
        String phone = request.getParameter("phone");
        String doctor = request.getParameter("doctor");
        String date = request.getParameter("appointment_date");
        String time = request.getParameter("appointment_time");

        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        	 Connection con = ConnectionProvider.getCon();
            String sql = "INSERT INTO appointments (patient_name, phone, doctor, appointment_date, appointment_time) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, doctor);
            ps.setString(4, date);
            ps.setString(5, time);

            int rows = ps.executeUpdate();
            con.close();

            if (rows > 0) {
                // Redirect to index.html with success query parameter
                response.sendRedirect("index.html?msg=success");
            } else {
                response.sendRedirect("index.html?msg=fail");
            }

        }  catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("index.html?msg=error");
        }
    }
}
