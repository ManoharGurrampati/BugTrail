package com.bugtrail.model;

public class Project {
	private int projectId;
	private String projectName;
	private String projectDesc;

	public Project(int projectId, String projectName, String projectDesc) {
		this.projectId = projectId;
		this.projectName = projectName;
		this.projectDesc = projectDesc;
	}
	
	public Project(int projectId, String projectName) {
		this.projectId = projectId;
		this.projectName = projectName;
	}
	
	public Project( String projectName, String projectDesc) {
		this.projectName = projectName;
		this.projectDesc = projectDesc;
	}

	public Project() {

	}

	public int getProjectId() {
		return projectId;
	}

	public String getProjectName() {
		return projectName;
	}

	public String getProjectDesc() {
		return projectDesc;
	}

	public void setProjectId(int project_id) {
		this.projectId = project_id;
	}

	public void setProjectName(String project_name) {
		this.projectName = project_name;
	}

	public void setProjectDesc(String project_desc) {
		this.projectDesc = project_desc;
	}

	@Override
	public String toString() {
		return "[projectId=" + projectId + ", projectName=" + projectName + ", projectDesc=" + projectDesc + "]";
	}

}
