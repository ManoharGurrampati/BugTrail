package com.bugtrail.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import com.bugtrail.dao.BugDAO;
import com.bugtrail.dao.ProjectDAO;
import com.bugtrail.enumeration.BugStatus;
import com.bugtrail.enumeration.UserRole;
import com.bugtrail.model.BugSummary;
import com.bugtrail.util.DBConnection;
import com.bugtrail.util.SessionUser;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/bugs/update-status")
public class UpdateStatusServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		SessionUser user = SessionUser.getLoginUser(request);
		try {
			BugSummary bug = findVisibleBug(request.getParameter("bugId"), user);
			if (bug == null) {
				request.setAttribute("error", "Bug not found in your projects.");
			} else {
				request.setAttribute("bug", bug);
				request.setAttribute("statuses", allowedStatuses(bug, user));
			}
		} catch (NumberFormatException e) {
			request.setAttribute("error", "Invalid bug.");
		} catch (SQLException | ClassNotFoundException e) {
			log("Loading update status page failed", e);
			request.setAttribute("error", "Something went wrong!");
		}
		request.getRequestDispatcher("/WEB-INF/views/update-status.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		SessionUser user = SessionUser.getLoginUser(request);
		try {
			BugSummary bug = findVisibleBug(request.getParameter("bugId"), user);
			BugStatus next = BugStatus.valueOf(String.valueOf(request.getParameter("status")));

			if (bug != null && allowedStatuses(bug, user).contains(next)) {
				try (Connection con = DBConnection.getConnection()) {
					BugDAO.insertHistory(bug.getBugId(), next, bug.getAssignedTo(), user.getUsername(), con);
				}
				response.sendRedirect(request.getContextPath() + "/bugs?projectId=" + bug.getProjectId());
				return;
			}
			request.setAttribute("error", "That status change is not allowed.");
		} catch (IllegalArgumentException e) {
			request.setAttribute("error", "Invalid bug or status.");
		} catch (SQLException | ClassNotFoundException e) {
			log("Status update failed", e);
			request.setAttribute("error", "Something went wrong!");
		}
		doGet(request, response);
	}

	private BugSummary findVisibleBug(String id, SessionUser user) throws SQLException, ClassNotFoundException {
		BugSummary bug = BugDAO.findById(Integer.parseInt(id));
		if (bug != null && ProjectDAO.isProjectMember(user.getUsername(), bug.getProjectId())) {
			return bug;
		}
		return null;
	}

	private List<BugStatus> allowedStatuses(BugSummary bug, SessionUser user) {
		BugStatus current = bug.getStatus();

		if (user.getRole() == UserRole.DEVELOPER && user.getUsername().equals(bug.getAssignedTo())) {
			if (current == BugStatus.OPEN)
				return List.of(BugStatus.IN_PROGRESS);
			if (current == BugStatus.IN_PROGRESS)
				return List.of(BugStatus.RESOLVED);
		}
		if (user.getRole() == UserRole.TESTER && current == BugStatus.RESOLVED) {
			return List.of(BugStatus.CLOSED, BugStatus.OPEN);
		}
		return List.of();
	}
}