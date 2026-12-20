package com.bugtrail.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.bugtrail.dao.UserDAO;
import com.bugtrail.enumeration.UserRole;
//import com.bugtrail.enumeration.UserRole;
import com.bugtrail.model.User;
import com.bugtrail.util.PasswordUtil;
import com.bugtrail.util.SessionUser;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	private static final Logger LOGGER = Logger.getLogger(LoginController.class.getName());

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/login.jsp");
		dispatcher.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");

		RequestDispatcher dispatcher;

		if (username == null || username.isBlank() || password == null || password.isBlank()) {
			dispatcher = request.getRequestDispatcher("/WEB-INF/views/login.jsp");
			String errorMsg = "Username or Password should not be blank!";
			request.setAttribute("errorMessage", errorMsg);
			dispatcher.forward(request, response);
		} else {
			try {
				User user = UserDAO.findByUsername(username);

				boolean isValid = (user != null) && (PasswordUtil.verifyPassword(password, user.getPassword()));

				if (isValid) {
					UserRole role = user.getRole();

					SessionUser sessionUser = new SessionUser(username, role);

					SessionUser.storeLoginUser(request, sessionUser);

					response.sendRedirect(request.getContextPath() + "/home");
				} else {
					dispatcher = request.getRequestDispatcher("/WEB-INF/views/login.jsp");
					String errorMsg = "Username or Password are incorrect !";
					request.setAttribute("errorMessage", errorMsg);
					dispatcher.forward(request, response);
				}
			} catch (SQLException | ClassNotFoundException e) {
				LOGGER.log(Level.SEVERE, "Database error during login for user", e);
				response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
				dispatcher = request.getRequestDispatcher("/WEB-INF/views/error.jsp");
				dispatcher.forward(request, response);
			}
		}
	}

}
