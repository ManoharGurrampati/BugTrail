package com.bugtrail.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.bugtrail.model.Project;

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
}
