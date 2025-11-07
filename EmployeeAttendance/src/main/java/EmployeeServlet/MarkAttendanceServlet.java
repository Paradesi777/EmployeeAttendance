package EmployeeServlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import DBUtil.DButil;
import EmployeeAttendance.Employee;

public class MarkAttendanceServlet extends HttpServlet {
	
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
		
	     
		response.setContentType("text/html");
		HttpSession session=request.getSession(false);
		if(session==null || session.getAttribute("employee")==null) {
			response.sendRedirect("login.html");
			return;
		}
		Employee emp=(Employee) session.getAttribute("employee");
		int emp_Id=emp.getId();
		LocalDate date=LocalDate.now();
		
		try {
			Connection con=DButil.getConnection();
			PreparedStatement pst=con.prepareStatement
					("select count(*) from attendance where emp_id=? and date=?");
			pst.setInt(1, emp_Id);
			pst.setDate(2, java.sql.Date.valueOf(date));
			ResultSet rs=pst.executeQuery();
			rs.next();
			if(rs.getInt(1)>0) {
				PrintWriter pw=response.getWriter();
				pw.println("<h3>Attendance Already Marked Today!</h3>");
				pw.println("<a href='dashboard.html'>Back to Dashboard</a>");
				return;
			}
			 PreparedStatement ps = con.prepareStatement(
		                "INSERT INTO attendance(emp_id, `date`,status) VALUES(?,?,?)");
		            ps.setInt(1, emp_Id);
		            ps.setDate(2, java.sql.Date.valueOf(date));
		            ps.setString(3, "Present");
		            ps.executeUpdate();

		            PrintWriter out = response.getWriter();
		            out.println("<html><body>");
		            out.println("<h3>Attendance Marked Successfully for " + date + "</h3>");
		            out.println("<a href='dashboard.html'>Back to Dashboard</a>");
		            out.println("</body></html>");
		            con.close();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	

}
