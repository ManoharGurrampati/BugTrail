package com.bugtrail.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.bugtrail.dao.ProjectDAO;
import com.bugtrail.model.User;
import com.bugtrail.service.ProjectService;
import com.bugtrail.util.SessionUser;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/manager/add-member")
public class AddMemberServlet extends HttpServlet {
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
		showPage(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String member = request.getParameter("username");
		String pId = request.getParameter("projectId");

		String manager = SessionUser.getLoginUser(request).getUsername();

		if (pId != null && !pId.isBlank()) {
			try {
				int projectId = Integer.parseInt(pId);
				if (ProjectDAO.isProjectMember(manager, projectId)) {
					List<User> users = ProjectDAO.findAddableUsers(projectId);
//					 Streams used here to find the username from list of objects.
					boolean isAddable = users.stream().anyMatch(u -> u.getUserName().equals(member));

					if (isAddable) {
						ProjectService.addMember(projectId, member);
						request.getSession().setAttribute("successMessage", "Member added successfully !");
						response.sendRedirect(request.getContextPath() + "/manager/add-member?projectId=" + projectId);
						return;
					}
					request.setAttribute("error", "That user can't be added!");
				}
			} catch (NumberFormatException e) {
				request.setAttribute("error", "Invalid Project");
			} catch (ClassNotFoundException | SQLException e) {
				log("Loading add-member page failed", e);
				request.setAttribute("error", "Something went wrong!");
			}
		}
		showPage(request, response);
	}

	private void showPage(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String manager = SessionUser.getLoginUser(request).getUsername();

		try {
			request.setAttribute("projects", ProjectDAO.findProjectsByUsername(manager));

			String pId = request.getParameter("projectId");

			if (pId != null && !pId.isBlank()) {
				int projectID = Integer.parseInt(pId);

				if (ProjectDAO.isProjectMember(manager, projectID)) {
					request.setAttribute("users", ProjectDAO.findAddableUsers(projectID));
					request.setAttribute("selectedProjectId", projectID);
				} else {
					request.getRequestDispatcher("/WEB-INF/views/add-member.jsp").forward(request, response);
				}
			}
		} catch (NumberFormatException e) {
			request.setAttribute("error", "Invalid Project");
		} catch (ClassNotFoundException | SQLException e) {
			log("Loading add-member page failed", e);
			request.setAttribute("error", "Something went wrong!");
		}
		request.getRequestDispatcher("/WEB-INF/views/add-member.jsp").forward(request, response);
	}

}
