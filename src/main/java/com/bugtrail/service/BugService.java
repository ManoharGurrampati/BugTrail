package com.bugtrail.service;

import java.sql.Connection;
import java.sql.SQLException;

import com.bugtrail.dao.BugDAO;
import com.bugtrail.enumeration.BugStatus;
import com.bugtrail.model.Bug;
import com.bugtrail.util.DBConnection;

public class BugService {

	public static void reportBug(Bug bug) throws ClassNotFoundException, SQLException {

		try (Connection con = DBConnection.getConnection()) {
			try {
				con.setAutoCommit(false);
				int bugId = BugDAO.insertBug(bug, con);
				BugDAO.insertHistory(bugId, BugStatus.OPEN, null, bug.getReporter(), con);
				con.commit();
			} catch (SQLException e) {
				con.rollback();
				throw e;
			}
		}

	}
}
