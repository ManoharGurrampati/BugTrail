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
		String url = System.getenv("DB_URL");
		String username = System.getenv("DB_USERNAME");
		String password = System.getenv("DB_PASSWORD");

		// No DB_URL means we are running locally, so use db.properties
		if (url == null) {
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

			url = prop.getProperty("db.url");
			username = prop.getProperty("db.username");
			password = prop.getProperty("db.password");
		}

		URL = url;
		USERNAME = username;
		PASSWORD = password;
	}

	private DBConnection() {

	}

	public static Connection getConnection() throws SQLException, ClassNotFoundException {
		Class.forName("com.mysql.cj.jdbc.Driver");

		return DriverManager.getConnection(URL, USERNAME, PASSWORD);
	}

}