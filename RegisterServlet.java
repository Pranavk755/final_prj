package com.hospital.web;

import java.io.*;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.hospital.db.ConnectionProvider;

import java.sql.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
//	private static final String DB_URL = "jdbc:mysql://localhost:3306/hospitaldb";
//    private static final String DB_USER = "root";  // change if needed
//    private static final String DB_PASS = "admin";  // change if needed

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        String email = request.getParameter("email");
        String uname = request.getParameter("uname");
        String password = request.getParameter("password_hash");
        String conpass = request.getParameter("con_pass");
       

        try {
//            Class.forName("com.mysql.jdbc.Driver");
//            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        	 Connection con = ConnectionProvider.getCon();
            String sql = "INSERT INTO users (id, email, uname, password_hash, con_pass) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.setString(2, email);
            ps.setString(3, uname);
            ps.setString(4, password);
            ps.setString(5, conpass);

            int rows = ps.executeUpdate();
            con.close();

            if (rows > 0) {
                // Redirect to index.html with success query parameter
                response.sendRedirect("login.html?msg=success");
            } else {
                response.sendRedirect("login.html?msg=fail");
            }

        }  catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("login.html?msg=error");
        }
    }
}
