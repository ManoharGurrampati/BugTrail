package com.bugtrail.filter;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.bugtrail.enumeration.UserRole;
import com.bugtrail.util.SessionUser;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebFilter("/manager/*")
public class ManagerFilter implements Filter {
	private static final Logger LOGGER = Logger.getLogger(ManagerFilter.class.getName());

	@Override
	public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain)
			throws IOException, ServletException {

		HttpServletRequest request = (HttpServletRequest) servletRequest;
		HttpServletResponse response = (HttpServletResponse) servletResponse;

		SessionUser sessionUser = SessionUser.findLoginUser(request);

		boolean isLoggedIn = (sessionUser == null) ? false : true;

		RequestDispatcher dispatcher;

		if (!isLoggedIn) {
			response.sendRedirect(request.getContextPath() + "/login");
		} else {
			UserRole role = sessionUser.getRole();
			if (!(UserRole.MANAGER == role)) {
				LOGGER.log(Level.WARNING, "Non-manager tried to access a manager page");
				response.setStatus(HttpServletResponse.SC_FORBIDDEN);
				dispatcher = request.getRequestDispatcher("/WEB-INF/views/403.jsp");
				dispatcher.forward(request, response);
			} else {
				chain.doFilter(request, response);
			}
		}
	}
}
