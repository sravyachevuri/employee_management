package employee_details;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class CreateAccount extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		int id=Integer.parseInt(req.getParameter("id"));
		String name=req.getParameter("nm");
		int salary=Integer.parseInt(req.getParameter("sal"));
		String address=req.getParameter("add");
		String email=req.getParameter("em");
		long contact=Long.parseLong(req.getParameter("con"));
		String password=req.getParameter("pass");

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3307/employee_details?user=root & password=root");
			
			PreparedStatement ps1=con.prepareStatement("select * from employee where email=? && eid=?");
			ps1.setString(1,email);
			ps1.setInt(2,id);
			ResultSet rs=ps1.executeQuery();
			if(rs.next())
			{
				PrintWriter pw=resp.getWriter();
				pw.println("<html><body>"+"<h1>Account Already Existed..please create another..</h1></body></html>");
			}
			else
			{
				PreparedStatement ps=con.prepareStatement("insert into employee values(?,?,?,?,?,?,?)");
				
				ps.setInt(1,id);
				ps.setString(2, name);
				ps.setInt(3,salary);
				ps.setString(4, address);
				ps.setString(5, email);
				ps.setLong(6, contact);
				ps.setString(7,password);
				ps.executeUpdate();
				
				//PrintWriter pw=resp.getWriter();
				//pw.println("<html><body>"+"<h1>Data Entered Successfully..</h1></body></html>");
				
				RequestDispatcher rd=req.getRequestDispatcher("loginaccount.html");
				rd.forward(req,resp);
			}				
		}				
	catch (ClassNotFoundException | SQLException e) {
		RequestDispatcher rd=req.getRequestDispatcher("createaccount.html");
		rd.include(req,resp);
		}
	}
}
