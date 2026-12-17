package com.bugtrail.model;

public class UserProject {
	private String userName;
	private int projectId;

	public UserProject(String userName, int projectId) {
		this.userName = userName;
		this.projectId = projectId;
	}

	@Override
	public String toString() {
		return "[userName=" + userName + ", projectId=" + projectId + "]";
	}

	public String getUserName() {
		return userName;
	}

	public int getProjectId() {
		return projectId;
	}
}
