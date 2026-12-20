package com.bugtrail.controller;

import java.io.IOException;
import java.sql.SQLException;

import com.bugtrail.dao.UserDAO;
//import com.bugtrail.enumeration.UserRole;
import com.bugtrail.model.User;
import com.bugtrail.util.PasswordUtil;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;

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
					dispatcher = request.getRequestDispatcher("/WEB-INF/views/home.jsp");
					dispatcher.forward(request, response);
				} else {
					dispatcher = request.getRequestDispatcher("/WEB-INF/views/login.jsp");
					String errorMsg = "Username or Password are incorrect !";
					request.setAttribute("errorMessage", errorMsg);
					dispatcher.forward(request, response);
				}
			} catch (SQLException | ClassNotFoundException e) {
//				Should display the error page where it says something went wrong with us..! please try after sometime.!
				e.printStackTrace();
			}
		}
	}

}
