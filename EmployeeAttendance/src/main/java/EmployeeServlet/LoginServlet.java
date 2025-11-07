package EmployeeServlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import DBUtil.DButil;
import EmployeeAttendance.Employee;

public class LoginServlet extends HttpServlet {
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
		
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		
		try {
			Connection con=DButil.getConnection();
			PreparedStatement pst=con.prepareStatement("Select * from employees where email=? AND password=?");
			pst.setString(1, email);
			pst.setString(2, password);
			ResultSet rs=pst.executeQuery();
			if(rs.next()) {
				Employee emp=new Employee(rs.getInt("id"),rs.getString("name")
						,rs.getString("email"),rs.getString("password"));
				HttpSession session=request.getSession();
				session.setAttribute("employee",emp);
				RequestDispatcher rd=request.getRequestDispatcher("dashboard.html");
				rd.forward(request, response);
			}else {
				response.setContentType("text/html");
				PrintWriter pw=response.getWriter();
				pw.println("Invalid email and password");
				pw.println("<a href=login.html> Back to login page</a>");
			}
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
