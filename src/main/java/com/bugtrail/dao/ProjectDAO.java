package com.bugtrail.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.bugtrail.enumeration.UserRole;
import com.bugtrail.model.Project;
import com.bugtrail.model.User;
import com.bugtrail.util.DBConnection;

public class ProjectDAO {

	public static int insertProject(Project p, Connection con) throws SQLException {

		String query = "insert into projects (project_name, project_desc) values (?, ?) ";

		try (PreparedStatement stmt = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
			stmt.setString(1, p.getProjectName());
			stmt.setString(2, p.getProjectDesc());

			if (stmt.executeUpdate() > 0) {
				try (ResultSet keys = stmt.getGeneratedKeys()) {
					if (keys.next()) {
						return keys.getInt(1);
					}
				}
			}
			throw new SQLException("Project insert failed: no id was generated");
		}
	}

	public static void insertUserProject(String username, int projectId, Connection con) throws SQLException {
		String query = "insert into users_projects (username, project_id) values (?,?)";

		try (PreparedStatement stmt = con.prepareStatement(query)) {
			stmt.setString(1, username);
			stmt.setInt(2, projectId);

			if (stmt.executeUpdate() == 0) {
				throw new SQLException("Adding the member to the project failed");
			}

		}
	}

	public static List<Project> findProjectsByUsername(String username) throws SQLException, ClassNotFoundException {

		String query = "select p.project_id, p.project_name " + "from users_projects as u inner join projects as p "
				+ "on u.project_id = p.project_id " + "where u.username = ?;";

		List<Project> list = new ArrayList<>();

		try (Connection con = DBConnection.getConnection(); PreparedStatement stmt = con.prepareStatement(query)) {
			stmt.setString(1, username);

			try (ResultSet set = stmt.executeQuery();) {
				while (set.next()) {
					int pId = set.getInt(1);
					String pName = set.getString(2);

					list.add(new Project(pId, pName));
				}
			}
		}
		return list;
	}

	public static List<User> findAddableUsers(int projectId) throws SQLException, ClassNotFoundException {
		String query = "select username, role from users " + "where username not in "
				+ "(select username from users_projects where project_id = ? ) "
				+ "and role in ('DEVELOPER', 'TESTER')";
		List<User> list = new ArrayList<>();
		try (Connection con = DBConnection.getConnection(); PreparedStatement stmt = con.prepareStatement(query)) {
			stmt.setInt(1, projectId);

			try (ResultSet set = stmt.executeQuery();) {
				while (set.next()) {
					list.add(new User(set.getString("username"), UserRole.valueOf(set.getString("role"))));
				}
			}
		}
		return list;
	}

	public static boolean isProjectMember(String username, int projectId) throws SQLException, ClassNotFoundException {

		String query = "select 1 from users_projects where username = ? and project_id = ?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement stmt = con.prepareStatement(query)) {
			stmt.setString(1, username);
			stmt.setInt(2, projectId);

			try (ResultSet set = stmt.executeQuery();) {
				return set.next();
			}

		}
	}

	public static List<String> findDevelopers(int projectId) throws SQLException, ClassNotFoundException {
		List<String> list = new ArrayList<>();
		
		String query = "select u.username from users as u "
		        + "join users_projects as up on u.username = up.username "
		        + "where up.project_id = ? and u.role = 'DEVELOPER'";
		try (Connection con = DBConnection.getConnection(); PreparedStatement stmt = con.prepareStatement(query)) {
			stmt.setInt(1, projectId);

			try (ResultSet set = stmt.executeQuery()) {
				while(set.next()) {
					list.add(set.getString(1));
				}
			}
		}

		return list;
	}
}
