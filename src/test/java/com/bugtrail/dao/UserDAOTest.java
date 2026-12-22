package com.bugtrail.dao;

import java.sql.SQLException;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import com.bugtrail.enumeration.UserRole;
import com.bugtrail.model.User;
import com.bugtrail.util.PasswordUtil;

public class UserDAOTest {

	@Test
	void userRecordExists() throws SQLException, ClassNotFoundException {
		String username = "devAdmin";
		String password = "mani@123";

		User user = UserDAO.findByUsername(username);

		Assertions.assertNotNull(user);

		Assertions.assertEquals(username, user.getUserName());
		Assertions.assertEquals("Dev Admin", user.getFullName());
		Assertions.assertEquals("admin@bugtrail.dev", user.getMailId());
		Assertions.assertEquals(UserRole.ADMIN, user.getRole());

		String hashedPassword = user.getPassword();
		Assertions.assertTrue(PasswordUtil.verifyPassword(password, hashedPassword));

	}

	@Test
	void userRecordNotExists() throws SQLException, ClassNotFoundException {
		String username = "dev ADMIN2";
		Assertions.assertNull(UserDAO.findByUsername(username));
	}

	@Test
	void existingEmail() throws SQLException, ClassNotFoundException {
		String email = "admin@bugtrail.dev";
		Assertions.assertTrue(UserDAO.existsByEmail(email));
	}

	@Test
	void unknownEmail() throws SQLException, ClassNotFoundException {
		String email = "nobody@bugtrail.dev";
		Assertions.assertFalse(UserDAO.existsByEmail(email));
	}
}
