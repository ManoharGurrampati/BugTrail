package com.bugtrail.service;

import java.sql.Connection;
import java.sql.SQLException;

import com.bugtrail.dao.ProjectDAO;
import com.bugtrail.model.Project;
import com.bugtrail.util.DBConnection;

public class ProjectService {

	public static void createProject(Project p, String username) throws ClassNotFoundException, SQLException {

		try (Connection con = DBConnection.getConnection()) {
			con.setAutoCommit(false);
			try {
				int projectId = ProjectDAO.insertProject(p, con);
				ProjectDAO.insertUserProject(username, projectId, con);
				con.commit();
			} catch (SQLException e) {
				con.rollback();
				throw e;
			}

		}

	}

	public static void addMember(int projectId, String username) throws ClassNotFoundException, SQLException {
		try (Connection con = DBConnection.getConnection()) {
			ProjectDAO.insertUserProject(username, projectId, con);
		}
	}

}
