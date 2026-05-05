package employee_details;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Edit extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id=Integer.parseInt(req.getParameter("id"));
 
        PrintWriter pw=resp.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/employee_details?user=root & password=root");

            PreparedStatement ps = con.prepareStatement("select * from employee where eid=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            pw.println("<html><body><center>");
            pw.println("<h2>Edit Employee</h2>");
            pw.println("<form action='update' method='post'>");
            pw.println("<input type='hidden' name='id' value='" + id + "'/><br><br>");

            if (rs.next()) {
                pw.println("Name: <input type='text' name='nm' value='" + rs.getString("ename") + "'/><br><br>");
                pw.println("Salary: <input type='text' name='sal' value='" + rs.getInt("esal") + "'/><br><br>");
                pw.println("Address: <input type='text' name='add' value='" + rs.getString("eaddress") + "'/><br><br>");
                pw.println("Email: <input type='text' name='em' value='" + rs.getString("email") + "'/><br><br>");
                pw.println("Contact: <input type='text' name='con' value='" + rs.getLong("econtact") + "'/><br><br>");
                pw.println("Password: <input type='text' name='pass' value='" + rs.getString("epassword") + "'/><br><br>");
            }

            pw.println("<button type='submit'>Update</button>");
            pw.println("</form>");
            pw.println("</center></body></html>");

            rs.close();
            ps.close();
            con.close();
        } catch (Exception e) {
        	System.out.println(e.getMessage());
            pw.println("<p>Error: " + e.getMessage() + "</p>");
        }
    }
}
