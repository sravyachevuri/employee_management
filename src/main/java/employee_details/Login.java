package employee_details;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Login extends HttpServlet{
		@Override
		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			String email=req.getParameter("em");
			String password=req.getParameter("pass");
			
			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3307/employee_details?user=root & password=root");
								
					PreparedStatement ps=con.prepareStatement("select * from employee where email=? and epassword=?");
					ps.setString(1, email);
					ps.setString(2, password);
					ResultSet rs=ps.executeQuery();
					if(rs.next())
					{
						req.setAttribute("em",email);
						RequestDispatcher rd=req.getRequestDispatcher("details");
						rd.forward(req, resp);
						
//						RequestDispatcher rd=req.getRequestDispatcher("home.html");
//						rd.forward(req, resp);
					}
					else
					{							
						PrintWriter pw=resp.getWriter();
						pw.println("<html><center><body>"+"<h1>Invalid Account so please Re-enter/Create Account</h1></body></center></html>");
							
						RequestDispatcher rd=req.getRequestDispatcher("loginaccount.html");
						rd.include(req, resp);	
					}
			}
			catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				System.out.println(e.getMessage());
			}
		}
		
	}	



