package com.bugtrail.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.bugtrail.enumeration.BugPriority;
import com.bugtrail.enumeration.BugStatus;
import com.bugtrail.model.Bug;
import com.bugtrail.model.BugSummary;
import com.bugtrail.util.DBConnection;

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

	public static List<BugSummary> findByProject(int projectId) throws ClassNotFoundException, SQLException {
		String query = "select b.bug_id, b.title, b.priority, bs.status, bs.assigned_to "
				+ "from bugs as b join bug_status_history as bs on b.bug_id = bs.bug_id "
				+ "where b.project_id = ? and bs.serial_no = "
				+ "(select max(serial_no) from bug_status_history where bug_id = b.bug_id)";

		List<BugSummary> list = new ArrayList<BugSummary>();

		try (Connection con = DBConnection.getConnection(); PreparedStatement stmt = con.prepareStatement(query);) {
			stmt.setInt(1, projectId);

			try (ResultSet set = stmt.executeQuery()) {
				while (set.next()) {
					int bugId = set.getInt(1);
					String title = set.getString(2);
					BugPriority priority = BugPriority.valueOf(set.getString(3));
					BugStatus status = BugStatus.valueOf(set.getString(4));
					String username = set.getString(5);
					list.add(new BugSummary(bugId, title, priority, status, username));
				}
			}
		}
		return list;
	}

	public static BugSummary findById(int bugId) throws SQLException, ClassNotFoundException {
		String query = "select b.bug_id, b.project_id, b.title, bs.status, bs.assigned_to "
		        + "from bugs as b join bug_status_history as bs "
		        + "on b.bug_id = bs.bug_id where b.bug_id = ? and bs.serial_no = "
		        + "(select max(serial_no) from bug_status_history where bug_id = b.bug_id)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement stmt = con.prepareStatement(query)) {
			stmt.setInt(1, bugId);

			try (ResultSet set = stmt.executeQuery()) {
				if (set.next()) {

					return new BugSummary(set.getInt("bug_id"), set.getInt("project_id"), set.getString("title"),
							BugStatus.valueOf(set.getString("status")), set.getString("assigned_to"));
				}
			}
		}
		return null;
	}

}
