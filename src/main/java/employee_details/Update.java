package employee_details;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Update extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("nm");
        int sal = Integer.parseInt(req.getParameter("sal"));
        String address = req.getParameter("add");
        String email = req.getParameter("em");
        long contact = Long.parseLong(req.getParameter("con"));
        String password = req.getParameter("pass");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/employee_details?user=root & password=root");

            PreparedStatement ps = con.prepareStatement(
                "update employee set ename=?, esal=?, eaddress=?, email=?, econtact=?, epassword=? where eid=?");

            ps.setString(1, name);
            ps.setInt(2, sal);
            ps.setString(3, address);
            ps.setString(4, email);
            ps.setLong(5, contact);
            ps.setString(6, password);
            ps.setInt(7, id);

            ps.executeUpdate();
            ps.close();
            con.close();

            // Back to 2-column table with buttons
            resp.sendRedirect("details?em=" + email);

        } catch (Exception e) {
        	System.out.println(e.getMessage());
            resp.setContentType("text/html");
            resp.getWriter().println("<p>Error updating: " + e.getMessage() + "</p>");
        }
    }
}
