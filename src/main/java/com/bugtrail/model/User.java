package com.bugtrail.model;

import com.bugtrail.enumeration.UserRole;

public class User {
	private String userName;
	private String fullName;
	private String mailId;
	private String password;
	private UserRole role;

	public String getUserName() {
		return userName;
	}

	public String getFullName() {
		return fullName;
	}

	public String getMailId() {
		return mailId;
	}

	public String getPassword() {
		return password;
	}

	public UserRole getRole() {
		return role;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public void setMailId(String mailId) {
		this.mailId = mailId;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setRole(UserRole role) {
		this.role = role;
	}

	public User(String userName, String fullName, String mailId, String password, UserRole role) {
		this.userName = userName;
		this.fullName = fullName;
		this.mailId = mailId;
		this.password = password;
		this.role = role;
	}

	public User(String userName, UserRole role) {
		this.userName = userName;
		this.role = role;
	}

	public User() {

	}

	@Override
	public String toString() {
		return "[userName=" + userName + ", fullName=" + fullName + ", mailId=" + mailId + ", role=" + role + "]";
	}

}
