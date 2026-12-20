package com.bugtrail.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.bugtrail.enumeration.UserRole;
import com.bugtrail.model.User;
import com.bugtrail.util.DBConnection;

public class UserDAO {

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
