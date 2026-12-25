package com.bugtrail.controller;

import java.io.IOException;
import java.sql.SQLException;

import com.bugtrail.dao.BugDAO;
import com.bugtrail.dao.ProjectDAO;
import com.bugtrail.util.SessionUser;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/bugs")
public class BugListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String username = SessionUser.getLoginUser(request).getUsername();
		try {
			request.setAttribute("projects", ProjectDAO.findProjectsByUsername(username));

			String pId = request.getParameter("projectId");

			if (pId != null && !pId.isBlank()) {
				int projectId = Integer.parseInt(pId);

				if (ProjectDAO.isProjectMember(username, projectId)) {
					request.setAttribute("bugs", BugDAO.findByProject(projectId));
					request.setAttribute("selectedProjectId", projectId);
				} else {
					request.setAttribute("error", "You are not a member of that project.");
				}
			}

		} catch (NumberFormatException e) {
			request.setAttribute("error", "Invalid project.");
		} catch (ClassNotFoundException | SQLException e) {
			log("Loading bug list failed", e);
			request.setAttribute("error", "Something went wrong!");
		}
		request.setAttribute("sessionRole", SessionUser.getLoginUser(request).getRole().name());
		request.getRequestDispatcher("/WEB-INF/views/bug-list.jsp").forward(request, response);
	}

}
