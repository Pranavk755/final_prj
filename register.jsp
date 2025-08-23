<%@page import="java.sql.*"%>
<%@page import="com.hospital.db.ConnectionProvider"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register</title>
    <link rel="stylesheet" href="register.css">
</head>
<body>
<header> 
    <div class="logo">
        <img src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRjnwCR1EvYCoGKArSnznHGvihjdgRTDJ-C6w&s" alt="Hospital logo"> 
        <h1>City Hospital</h1>
    </div>
</header>
  
<div id="navbar">
    <a href="index.html">Home</a> 
    <a href="about.jsp">About us</a>
    <a href="appointment.jsp">Appointment</a>
    <a href="services.jsp">Our Services</a>
    <a href="login.jsp">Login</a>
</div>

<div class="wrapper">

    <% 
    // Show messages after RegisterServlet redirects
    String msg = request.getParameter("msg");
    if ("done".equals(msg)) {
    %>
        <h3 class="alert success">Registration Successful!</h3>
    <% } else if ("wrong".equals(msg)) { %>
        <h3 class="alert error">Something went wrong! Try Again!</h3>
    <% } %>

    <%
    // Auto-generate Patient ID
    int id = 1;
    try {
    	 Connection con = ConnectionProvider.getCon();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT MAX(id) FROM users");  // assume 'users' table for patients
        if (rs.next()) {
            id = rs.getInt(1) + 1;
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    %>

    <form action="RegisterServlet" method="post">
        <h1>Register</h1>
        
        <div class="inputbox">
            <input type="number" name="id" value="<%=id%>" readonly>
        </div>

        <div class="inputbox">
            <input type="text" placeholder="Email" name="email" required>
        </div>
        
        <div class="inputbox">
            <input type="text" placeholder="Username" name="uname" required>
        </div>
       
        <div class="inputbox">
            <input type="password" placeholder="Password" name="password_hash" required>
        </div>
        
        <div class="inputbox">
            <input type="password" placeholder="Confirm password" name="con_pass" required>
        </div>

        <button type="submit" class="btn">Register</button>
    </form>
</div>

<footer>
  <div class="footer-container">
    <p>© 2025 City Hospital. All Rights Reserved.</p>
    <div class="footer-links">
      <a href="#">Privacy Policy</a>
      <a href="#">Terms of Service</a>
      <a href="#">Contact Us</a>
    </div>
  </div>
</footer>
</body>
</html>
