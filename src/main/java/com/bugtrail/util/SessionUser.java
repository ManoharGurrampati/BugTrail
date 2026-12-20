package com.bugtrail.util;

import com.bugtrail.enumeration.UserRole;
import com.bugtrail.exception.NotLoggedInException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

// Who is logged in, as the session sees them. 
//Holds only the username and role (never the password or the User object). 
//Immutable: built once at login.

public class SessionUser {

	private static final String SESSION_KEY = "SimpleKey";

	private final String username;
	private final UserRole role;

	public SessionUser(String username, UserRole role) {
		if (username == null || username.isBlank() || role == null) {
			throw new IllegalArgumentException("username and role must not be null or blank");
		}
		this.username = username;
		this.role = role;
	}

	public String getUsername() {
		return username;
	}

	public UserRole getRole() {
		return role;
	}

	// Writer: called only by the login servlet.
	// Discards any old session and starts a fresh one, so a session ID that
	// existed before login can never be reused after login.
	public static void storeLoginUser(HttpServletRequest req, SessionUser currentUser) {
		HttpSession oldSession = req.getSession(false);
		if (oldSession != null) {
			oldSession.invalidate();
		}
		HttpSession session = req.getSession(true);
		session.setAttribute(SESSION_KEY, currentUser);
	}

	// Quiet reader: used by the access-control filter.
	// Never creates a session; returns null if nobody is logged in.
	public static SessionUser findLoginUser(HttpServletRequest req) {
		HttpSession session = req.getSession(false);
		if (session == null) {
			return null;
		}
		return (SessionUser) session.getAttribute(SESSION_KEY);
	}

	// Strict reader: used by every module.
	// Throws NotLoggedInException if nobody is logged in.
	public static SessionUser getLoginUser(HttpServletRequest req) {
		SessionUser currentUser = findLoginUser(req);
		if (currentUser == null) {
			throw new NotLoggedInException(
					"No logged-in user found in the session. Check that the access-control filter covers this URL.");
		}
		return currentUser;
	}
}