package com.bugtrail.util;

import org.junit.jupiter.api.Assertions;

import org.junit.jupiter.api.Test;

public class PasswordUtilTest {
//	Correct Password
	@Test
	void correctPasswordMatchesItsHash() {
		String hash = PasswordUtil.hashPassword("Manohar@123");
		Assertions.assertTrue(PasswordUtil.verifyPassword("Manohar@123", hash));
	}

//	Wrong Password
	@Test
	void wrongPasswordRejects() {
		String hash = PasswordUtil.hashPassword("Manohar@123");
		Assertions.assertFalse(PasswordUtil.verifyPassword("Manohar@1234", hash));
	}

//	Testing With Null.
	@Test
	void hashingNullThrows() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> PasswordUtil.hashPassword(null));
	}

//	Testing With Empty String
	@Test
	void hashingEmptyThrows() {
		Assertions.assertThrows(IllegalArgumentException.class, () -> PasswordUtil.hashPassword(""));
	}

//  Testing null password against a real hash
	@Test
	void nullPasswordCheck() {
		String hash = PasswordUtil.hashPassword("Manohar@123");
		Assertions.assertFalse(PasswordUtil.verifyPassword(null, hash));
	}

}
