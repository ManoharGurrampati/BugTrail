package com.bugtrail.filter;

import java.io.IOException;

import com.bugtrail.util.SessionUser;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// The security guard: every request to the app passes through here first.
@WebFilter("/*")
public class AuthFilter implements Filter {

	@Override
	public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain)
			throws IOException, ServletException {

		// The parameters come in a general type, so change them to the HTTP type.
		HttpServletRequest request = (HttpServletRequest) servletRequest;
		HttpServletResponse response = (HttpServletResponse) servletResponse;

		// The address the user asked for, without the app name.
		// Example: "/BugTrail/home" becomes "/home".
		String path = request.getRequestURI().substring(request.getContextPath().length());

		// Pages anyone can open, even without logging in.
		boolean isOpenPage = path.equals("/") || path.equals("/index.jsp") || path.equals("/login")
				|| path.startsWith("/images/");

		// Is somebody logged in? (null means nobody)
		boolean isLoggedIn = SessionUser.findLoginUser(request) != null;

		if (isOpenPage || isLoggedIn) {
			// Let the request go on to the page it asked for.
			chain.doFilter(request, response);
		} else {
			// Not allowed: send the user to the login page.
			response.sendRedirect(request.getContextPath() + "/login");
		}
	}
}