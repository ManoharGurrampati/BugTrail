package com.bugtrail.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.bugtrail.enumeration.UserRole;
import com.bugtrail.model.User;
import com.bugtrail.util.DBConnection;

public class UserDAO {

//	Insert User Object into Users table.
	public static boolean insertUserRecord(User user) throws SQLException, ClassNotFoundException {
		boolean status = false;

		String query = "insert into users (username, fullname, mail_id, password, role) values (?,?,?,?,?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement stmt = con.prepareStatement(query);) {

			stmt.setString(1, user.getUserName());
			stmt.setString(2, user.getFullName());
			stmt.setString(3, user.getMailId());
			stmt.setString(4, user.getPassword());
			stmt.setString(5, user.getRole().name());

			int n = stmt.executeUpdate();
			if (n > 0) {
				return true;
			}
		}
		return status;
	}

//	Retrive the record with email_id (Check whether email_id is exists or not).
	public static boolean existsByEmail(String emailId) throws SQLException, ClassNotFoundException {

		String query = "select username from users where mail_id = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement stmt = con.prepareStatement(query);) {

			stmt.setString(1, emailId);

			try (ResultSet set = stmt.executeQuery();) {
				return set.next();
			}

		}
	}

//	Retrive the record with username.
	public static User findByUsername(String searchUsername) throws SQLException, ClassNotFoundException {

		String query = "Select username, fullname, mail_id, password, role from users where username = ? ";

		try (Connection con = DBConnection.getConnection(); PreparedStatement stmt = con.prepareStatement(query);) {
			stmt.setString(1, searchUsername);
			try (ResultSet set = stmt.executeQuery();) {
				if (set.next()) {
					String username = set.getString("username");
					String fullname = set.getString("fullname");
					String mail_id = set.getString("mail_id");
					String password = set.getString("password");
					UserRole role = UserRole.valueOf(set.getString("role"));

					return new User(username, fullname, mail_id, password, role);
				}
			}
		}
		return null;
	}

}
