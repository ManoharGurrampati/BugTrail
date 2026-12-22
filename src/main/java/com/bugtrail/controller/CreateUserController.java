package com.bugtrail.controller;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.bugtrail.dao.UserDAO;
import com.bugtrail.enumeration.UserRole;
import com.bugtrail.model.User;
import com.bugtrail.util.PasswordUtil;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/users/create")
public class CreateUserController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final Logger LOGGER = Logger.getLogger(CreateUserController.class.getName());

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/WEB-INF/views/create-user.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String username = trim(request.getParameter("username"));
		String fullname = trim(request.getParameter("fullname"));
		String mailId = trim(request.getParameter("email"));
		String password = request.getParameter("password");
		String role = request.getParameter("role");

		String error = validate(fullname, username, mailId, password, role);

		if (error != null) {
			request.setAttribute("error", error);
			request.getRequestDispatcher("/WEB-INF/views/create-user.jsp").forward(request, response);
			return;
		}

		try {
			if (UserDAO.findByUsername(username) != null) {
				String userNameError = "Username Already Exists !";
				request.setAttribute("error", userNameError);
				request.getRequestDispatcher("/WEB-INF/views/create-user.jsp").forward(request, response);
				return;
			} else if (UserDAO.existsByEmail(mailId)) {
				String emailError = "Email_Id Already Exists !";
				request.setAttribute("error", emailError);
				request.getRequestDispatcher("/WEB-INF/views/create-user.jsp").forward(request, response);
				return;
			} else {
				String hashedPassword = PasswordUtil.hashPassword(password);

				User user = new User(username, fullname, mailId, hashedPassword, UserRole.valueOf(role));

				if (UserDAO.insertUserRecord(user)) {
					response.sendRedirect(request.getContextPath() + "/admin/users/create?created=true");
				} else {
					LOGGER.log(Level.WARNING, "Insert returned false while creating user: " + username);
					response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
					request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
				}
			}
		} catch (SQLException | ClassNotFoundException e) {
			LOGGER.log(Level.SEVERE, "Database error during Account Creation for user", e);
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			request.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(request, response);
		}

	}

	private static String trim(String value) {
		return value == null ? "" : value.trim();
	}

	private static String validate(String fullname, String username, String mailId, String password, String role) {
		if (fullname.isEmpty() || username.isEmpty() || mailId.isEmpty() || password == null || password.isBlank()
				|| role == null || role.isBlank()) {
			return "All fields are required.";
		}
		if (fullname.length() > 100 || username.length() > 100) {
			return "Full name and username can have at most 100 characters.";
		}
		if (mailId.length() > 150 || !mailId.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) {
			return "Please enter a valid email address.";
		}
		if (password.length() < 8 || password.getBytes(StandardCharsets.UTF_8).length > 72) {
			return "Password must be 8 to 72 characters.";
		}
		try {
			UserRole.valueOf(role);
		} catch (IllegalArgumentException e) {
			return "Please select a valid role.";
		}
		return null;
	}

}
