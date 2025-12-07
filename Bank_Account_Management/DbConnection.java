package Bank_Account_Management;

import java.sql.*;

public class DbConnection {
	
	private static String url = "jdbc:mysql://localhost:3306/bank";
	private static String user = "root";
	private static String password = "root";
	
	public static Connection getConnection() throws SQLException {
		Connection conn = DriverManager.getConnection(url,user,password);
		return conn;

	}

}
