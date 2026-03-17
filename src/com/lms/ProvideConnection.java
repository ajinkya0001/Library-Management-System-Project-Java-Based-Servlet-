package com.lms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ProvideConnection {
	public static Connection giveConnection() throws ClassNotFoundException, SQLException {
		String url = "jdbc:mysql://localhost:3306/library_db?user=root&password=pass@3808";
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("DRIVER CLASS LOADED AND REGISTERR");
		Connection con = DriverManager.getConnection(url);
		return con;
		
		
	}
}
