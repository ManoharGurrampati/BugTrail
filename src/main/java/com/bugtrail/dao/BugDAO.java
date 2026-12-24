package com.bugtrail.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.bugtrail.enumeration.BugStatus;
import com.bugtrail.model.Bug;

public class BugDAO {
	public static int insertBug(Bug bug, Connection con) throws SQLException {
		String query = "insert into bugs(project_id, title, bug_desc, priority, reporter) values (?,?,?,?,?)";

		try (PreparedStatement stmt = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {

			stmt.setInt(1, bug.getProjectId());
			stmt.setString(2, bug.getTitle());
			stmt.setString(3, bug.getBugDesc());
			stmt.setString(4, String.valueOf(bug.getPriority()));
			stmt.setString(5, bug.getReporter());
			if (stmt.executeUpdate() > 0) {
				try (ResultSet keys = stmt.getGeneratedKeys()) {
					if (keys.next()) {
						return keys.getInt(1);
					}
				}
			}
			throw new SQLException("Bug insert failed: no id was generated");
		}
	}

	public static void insertHistory(int bugId, BugStatus status, String assignedTo, String changedBy, Connection con)
			throws SQLException {

		String query = "insert into bug_status_history (bug_id, status, assigned_to, changed_by) values (?,?,?,?)";

		try (PreparedStatement stmt = con.prepareStatement(query)) {
			stmt.setInt(1, bugId);
			stmt.setString(2, String.valueOf(status));
			stmt.setString(3, assignedTo);
			stmt.setString(4, changedBy);
			
			if (stmt.executeUpdate() == 0) {
				 throw new SQLException("Adding the bug to the history_table failed");
			}
		}

	}
}
