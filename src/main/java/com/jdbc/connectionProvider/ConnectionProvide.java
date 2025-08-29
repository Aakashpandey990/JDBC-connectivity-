package com.jdbc.connectionProvider;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionProvide {
	private static String url="jdbc:mysql://localhost:3306/ap";
	private static String user = "root";
	private static String pass="12345678@";
	
	public static Connection getJdbcConn() throws SQLException {
		return DriverManager.getConnection(url, user, pass);
	}
}
