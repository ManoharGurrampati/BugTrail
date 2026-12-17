package com.bugtrail.util;

import at.favre.lib.crypto.bcrypt.BCrypt;

/**
 * Password hashing helper (BCrypt). The salt is generated automatically and
 * stored inside the hash string, so no separate salt column is needed.
 */
public final class PasswordUtil {

	// Each +1 doubles the work. Raise this as hardware gets faster.
	private static final int COST = 10;

	private PasswordUtil() {
		
	}

	/**
	 * Registration: returns the 60-character hash to store in users.password.
	 */
	public static String hashPassword(String plainPassword) {
		if (plainPassword == null || plainPassword.isEmpty()) {
			throw new IllegalArgumentException("Password must not be null or empty");
		}
		return BCrypt.withDefaults().hashToString(COST, plainPassword.toCharArray());
	}

	/**
	 * Login: true only if the typed password matches the stored hash. Missing input
	 * or a malformed hash simply means "no match".
	 */
	public static boolean verifyPassword(String plainPassword, String storedHash) {
		if (plainPassword == null || storedHash == null) {
			return false;
		}
		BCrypt.Result result = BCrypt.verifyer().verify(plainPassword.toCharArray(), storedHash);
		return result.verified;
	}
}