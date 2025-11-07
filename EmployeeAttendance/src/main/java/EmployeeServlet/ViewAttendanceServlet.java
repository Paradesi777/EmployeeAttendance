package EmployeeServlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import DBUtil.DButil;
import EmployeeAttendance.Employee;
public class ViewAttendanceServlet extends HttpServlet {
	
	public  void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if(session == null || session.getAttribute("employee") == null){
            res.sendRedirect("login.html");
            return;
        }

        Employee emp = (Employee) session.getAttribute("employee");
        int empId = emp.getId();

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h2>Attendance History for " + emp.getName() + "</h2>");
        out.println("<a href='dashboard.html'>Back to Dashboard</a><br><br>");

        try {
            Connection con = DButil.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "SELECT date, status FROM attendance WHERE emp_id=? ORDER BY date DESC");
            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            out.println("<table border='1' cellpadding='5'>");
            out.println("<tr><th>Date</th><th>Status</th></tr>");
            while(rs.next()){
                out.println("<tr><td>" + rs.getDate("date") + "</td><td>" + rs.getString("status") + "</td></tr>");
            }
            out.println("</table>");

            con.close();
        } catch(Exception e){
            e.printStackTrace();
        }
    }

}
