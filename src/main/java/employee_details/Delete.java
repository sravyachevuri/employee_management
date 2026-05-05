package employee_details;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class Delete extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3307/employee_details?user=root & password=root");

            PreparedStatement ps = con.prepareStatement("delete from employee where eid=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            ps.close();
            con.close();

            resp.sendRedirect("loginaccount.html");

        } catch (Exception e) {
            e.printStackTrace();
            resp.setContentType("text/html");
            resp.getWriter().println("<p>Error deleting: " + e.getMessage() + "</p>");
        }
    }
}


