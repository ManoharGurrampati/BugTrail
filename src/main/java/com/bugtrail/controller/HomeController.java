package com.bugtrail.controller;

import java.io.IOException;

import com.bugtrail.enumeration.UserRole;
import com.bugtrail.util.SessionUser;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/home")
public class HomeController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		SessionUser sessionUser = SessionUser.getLoginUser(request);
		String username = sessionUser.getUsername();
		UserRole role = sessionUser.getRole();

		request.setAttribute("username", username);
		request.setAttribute("role", role);

		RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/views/home.jsp");
		dispatcher.forward(request, response);
	}
}
