package com.bugtrail.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

import com.bugtrail.model.Project;
import com.bugtrail.service.ProjectService;
import com.bugtrail.util.SessionUser;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/manager/create-project")
public class CreateProjectServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		if (session != null) {
			String message = (String) session.getAttribute("successMessage");
			if (message != null) {
				request.setAttribute("successMessage", message);
				session.removeAttribute("successMessage");
			}
		}
		request.getRequestDispatcher("/WEB-INF/views/create-project.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String pName = trim(request.getParameter("projectName"));
		String pDesc = trim(request.getParameter("projectDesc"));

		String error = validate(pName, pDesc);

		if (error != null) {
			request.setAttribute("error", error);
			request.getRequestDispatcher("/WEB-INF/views/create-project.jsp").forward(request, response);
			return;
		}

		String username = SessionUser.getLoginUser(request).getUsername();

		Project project = new Project(pName, pDesc);

		try {
			ProjectService.createProject(project, username);
			String successMsg = "Project Created Successfully!";
			HttpSession session = request.getSession();
			session.setAttribute("successMessage", successMsg);
			response.sendRedirect(request.getContextPath() + "/manager/create-project");
		} catch (SQLIntegrityConstraintViolationException e) {
			request.setAttribute("error", "Project already exists.");
			request.getRequestDispatcher("/WEB-INF/views/create-project.jsp").forward(request, response);
		} catch (SQLException | ClassNotFoundException e) {
			log("Create project failed", e);
			request.setAttribute("error", "Something went wrong. Please try again.");
			request.getRequestDispatcher("/WEB-INF/views/create-project.jsp").forward(request, response);
		}
	}

	private static String trim(String value) {
		return value == null ? "" : value.trim();
	}

	private static String validate(String projectName, String projectDesc) {
		if ( projectDesc.isBlank() || projectName.isBlank()) {
			return "All fields are required.";
		}
		if (projectName.length() > 150) {
			return "Project name can have at most 150 characters.";
		}
		if (projectDesc.length() > 300) {
			return "Project description can have at most 300 characters.";
		}
		return null;
	}

}
