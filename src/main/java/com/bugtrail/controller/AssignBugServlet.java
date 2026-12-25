package com.bugtrail.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import com.bugtrail.dao.BugDAO;
import com.bugtrail.dao.ProjectDAO;
import com.bugtrail.enumeration.BugStatus;
import com.bugtrail.model.BugSummary;
import com.bugtrail.util.DBConnection;
import com.bugtrail.util.SessionUser;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/manager/assign-bug")
public class AssignBugServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String bugIdParam = request.getParameter("bugId");

		try {
			if (bugIdParam != null && !bugIdParam.isBlank()) {
				int bugId = Integer.parseInt(bugIdParam);
				BugSummary bug = BugDAO.findById(bugId);
				String username = SessionUser.getLoginUser(request).getUsername();

				if (bug != null && ProjectDAO.isProjectMember(username, bug.getProjectId())) {
					request.setAttribute("bug", bug);
					request.setAttribute("developers", ProjectDAO.findDevelopers(bug.getProjectId()));
				} else {
					request.setAttribute("error", "Bug not found in your projects.");
				}
			}
		} catch (NumberFormatException e) {
			request.setAttribute("error", "Invalid bug.");
		} catch (SQLException | ClassNotFoundException e) {
			log("Loading developer list failed", e);
			request.setAttribute("error", "Something went wrong!");
		}
		request.getRequestDispatcher("/WEB-INF/views/assign-bug.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String manager = SessionUser.getLoginUser(request).getUsername();
		String developer = request.getParameter("developer");

		try {
			int bugId = Integer.parseInt(request.getParameter("bugId"));
			BugSummary bug = BugDAO.findById(bugId);

			if (bug != null && bug.getStatus() != BugStatus.CLOSED
					&& ProjectDAO.isProjectMember(manager, bug.getProjectId())
					&& ProjectDAO.findDevelopers(bug.getProjectId()).contains(developer)) {

				try (Connection con = DBConnection.getConnection()) {
					BugDAO.insertHistory(bugId, bug.getStatus(), developer, manager, con);
				}
				response.sendRedirect(request.getContextPath() + "/bugs?projectId=" + bug.getProjectId());
				return;
			}
			request.setAttribute("error", "This bug cannot be assigned to that user.");
		} catch (NumberFormatException e) {
			request.setAttribute("error", "Invalid bug.");
		} catch (SQLException | ClassNotFoundException e) {
			log("Assign bug failed", e);
			request.setAttribute("error", "Something went wrong!");
		}
		doGet(request, response);
	}

}
