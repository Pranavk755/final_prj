package com.hospital.web;

import java.io.*;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.hospital.db.ConnectionProvider;

import java.sql.*;

@WebServlet("/AddPatientServlet")
public class AddPatientServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
//	private static final String DB_URL = "jdbc:mysql://localhost:3306/hospitaldb";
//    private static final String DB_USER = "root";  // change if needed
//    private static final String DB_PASS = "admin";  // change if needed
//	

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        String name = request.getParameter("name");
        int age = Integer.parseInt(request.getParameter("age"));
        String gender = request.getParameter("gender");
        String contact = request.getParameter("contact");
        String address = request.getParameter("address");
        String blood = request.getParameter("blood_group");
        String disease = request.getParameter("disease");
        String doctor = request.getParameter("doctor");
        String adate = request.getParameter("admission_date");
        String ddate = request.getParameter("discharge_date");
        String rno = request.getParameter("room_number");
       

        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        	 Connection con = ConnectionProvider.getCon();
            String sql = "INSERT INTO patients (name, age, gender, contact, address, blood_group, disease, doctor, admission_date, discharge_date, room_number) VALUES (? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,?)";
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, contact);
            ps.setString(5, address);
            ps.setString(6, blood);
            ps.setString(7, disease);
            ps.setString(8, doctor);
            ps.setString(9, adate);
            ps.setString(10, ddate);
            ps.setString(11, rno);
            
            int rows = ps.executeUpdate();

            if (rows > 0) {
                ResultSet rs = ps.getGeneratedKeys();  // get generated PID
                if (rs.next()) {
                    int pid = rs.getInt(1);

                    // ✅ Send PID to confirmation page
                    response.sendRedirect("home.html?pid=" +pid);
                }
            } else {
                out.println("Error: Patient not added.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error: " + e.getMessage());
        }
    }
}