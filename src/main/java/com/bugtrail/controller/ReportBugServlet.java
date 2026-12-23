package com.bugtrail.controller;

import java.io.IOException;
import java.sql.SQLException;

import com.bugtrail.dao.ProjectDAO;
import com.bugtrail.enumeration.BugPriority;
import com.bugtrail.model.Bug;
import com.bugtrail.service.BugService;
import com.bugtrail.util.SessionUser;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/tester/report-bug")
public class ReportBugServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session != null) {
			request.setAttribute("successMessage", session.getAttribute("successMessage"));
			session.removeAttribute("successMessage");
		}
		showPage(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String title = trim(request.getParameter("title"));
		String desc = trim(request.getParameter("desc"));
		String username = SessionUser.getLoginUser(request).getUsername();

		String error = validate(title, desc);
		if (error == null) {
			try {
				int projectId = Integer.parseInt(request.getParameter("projectId"));
				BugPriority priority = BugPriority.valueOf(trim(request.getParameter("priority")));

				if (ProjectDAO.isProjectMember(username, projectId)) {
					BugService.reportBug(new Bug(projectId, title, desc, priority, username));
					request.getSession().setAttribute("successMessage", "Bug reported successfully!");
					response.sendRedirect(request.getContextPath() + "/tester/report-bug");
					return;
				}
				error = "You cannot report bugs in that project.";
			} catch (IllegalArgumentException e) { 
				error = "Invalid project or priority.";
			} catch (ClassNotFoundException | SQLException e) {
				log("Report bug failed", e);
				error = "Something went wrong!";
			}
		}
		request.setAttribute("error", error);
		showPage(request, response);
	}

	private void showPage(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String username = SessionUser.getLoginUser(request).getUsername();
		try {
			request.setAttribute("projects", ProjectDAO.findProjectsByUsername(username));
		} catch (ClassNotFoundException | SQLException e) {
			log("Loading report bug page failed", e);
			request.setAttribute("error", "Something went wrong!");
		}
		request.getRequestDispatcher("/WEB-INF/views/report-bug.jsp").forward(request, response);
	}

	private static String trim(String value) {
		return value == null ? "" : value.trim();
	}

	private static String validate(String title, String desc) {
		if (title.isEmpty() || desc.isEmpty())
			return "All fields are required.";
		if (title.length() > 150)
			return "Title can have at most 150 characters.";
		if (desc.length() > 1000)
			return "Description can have at most 1000 characters.";
		return null;
	}

}
