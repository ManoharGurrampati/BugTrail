package com.bugtrail.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

	private static final String URL;
	private static final String USERNAME;
	private static final String PASSWORD;

	static {
		Properties prop = new Properties();
		try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
			if (in == null) {
				throw new IllegalStateException("db.properties not found in src/main/resources. "
						+ "Copy db.properties.example to db.properties and fill in your values.");
			}
			prop.load(in);
		} catch (IOException e) {
			throw new IllegalStateException("Could not read db.properties", e);
		}

		URL = prop.getProperty("db.url");
		USERNAME = prop.getProperty("db.username");
		PASSWORD = prop.getProperty("db.password");
	}

	private DBConnection() {

	}

	public static Connection getConnection() throws SQLException, ClassNotFoundException {
		Connection con = null;

		Class.forName("com.mysql.cj.jdbc.Driver");
		
		con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

		return con;
	}

}
