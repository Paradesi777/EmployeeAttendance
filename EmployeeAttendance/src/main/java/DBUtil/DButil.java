package DBUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DButil {
	private static final String url="jdbc:mysql://localhost:3306/attendance_db";
	private static final String username="root";
	private static final String password="paradesi";
	public static Connection getConnection() throws ClassNotFoundException, SQLException {
		Class.forName("com.mysql.cj.jdbc.Driver");	
		return DriverManager.getConnection(url,username,password);
	}
   
	
}
