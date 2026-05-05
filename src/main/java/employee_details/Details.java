package employee_details;

import javax.servlet.http.HttpServlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Details extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {

	    String email = (String) req.getAttribute("em");
	    
	    
	    if (email == null) {
	        email = req.getParameter("em");  
	    }
	    
	    PrintWriter pw = resp.getWriter();

	    pw.println("<html><body>");
	    pw.println("<h2>Employee Details</h2>");

	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        Connection con = DriverManager.getConnection(
	            "jdbc:mysql://localhost:3307/employee_details?user=root && password=root");

	        PreparedStatement ps = con.prepareStatement("select * from employee where email=?");
	        ps.setString(1, email);
	        ResultSet rs = ps.executeQuery();

	        pw.println("<table border='1'>");
	        pw.println("<tr><th>Property</th><th>Value</th></tr>");

	        int id = 0;
	        
	        if (rs.next()) {
	            id = rs.getInt("eid");
	            pw.println("<tr><td>ID:</td><td>" + id + "</td></tr>");
	            pw.println("<tr><td>Name:</td><td>" + rs.getString("ename") + "</td></tr>");
	            pw.println("<tr><td>Salary:</td><td>" + rs.getInt("esal") + "</td></tr>");
	            pw.println("<tr><td>Address:</td><td>" + rs.getString("eaddress") + "</td></tr>");
	            pw.println("<tr><td>Email:</td><td>" + rs.getString("email") + "</td></tr>");
	            pw.println("<tr><td>Contact:</td><td>" + rs.getLong("econtact") + "</td></tr>");
	          //pw.println("<tr><td>Password:</td><td>" + rs.getString("epassword") + "</td></tr>");

	        } else {
	            pw.println("<tr><td colspan='2'>No data found</td></tr>");
	        }
	        pw.println("</table>");

	        // Buttons BELOW table
	        if (id > 0) {
	            pw.println("<br><br>");
	            pw.println("<a href='edit?id=" + id + "'><button>Edit</button></a>");
	            pw.println("<a href='delete?id=" + id + "'><button>Delete</button></a>");
	      
	        }
	        pw.println("</body></html>");

	        rs.close();
	        ps.close();
	        con.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	        pw.println("<p>Error : " + e.getMessage() + "</p>");
	    }
	}
}
	
