package com.bugtrail.model;

import java.time.LocalDateTime;

import com.bugtrail.enumeration.BugPriority;

public class Bug {

	private int bugId;
	private int projectId;
	private String title;
	private String bugDesc;
	private BugPriority priority;
	private LocalDateTime createdDate;
	private String reporter;

	public Bug(int bugId, int projectId, String title, String bugDesc, BugPriority priority, LocalDateTime createdDate,
			String reporter) {
		this.bugId = bugId;
		this.projectId = projectId;
		this.title = title;
		this.bugDesc = bugDesc;
		this.priority = priority;
		this.createdDate = createdDate;
		this.reporter = reporter;
	}

	public Bug(int projectId, String title, String bugDesc, BugPriority priority, String reporter) {
		this.projectId = projectId;
		this.title = title;
		this.bugDesc = bugDesc;
		this.priority = priority;
		this.reporter = reporter;
	}

	public Bug() {
	}

	public int getBugId() {
		return bugId;
	}

	public int getProjectId() {
		return projectId;
	}

	public String getTitle() {
		return title;
	}

	public String getBugDesc() {
		return bugDesc;
	}

	public BugPriority getPriority() {
		return priority;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public String getReporter() {
		return reporter;
	}

	public void setBugId(int bugId) {
		this.bugId = bugId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setBugDesc(String bugDesc) {
		this.bugDesc = bugDesc;
	}

	public void setPriority(BugPriority priority) {
		this.priority = priority;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public void setReporter(String reporter) {
		this.reporter = reporter;
	}

	@Override
	public String toString() {
		return "[bugId=" + bugId + ", projectId=" + projectId + ", title=" + title + ", bugDesc=" + bugDesc
				+ ", priority=" + priority + ", createdDate=" + createdDate + ", reporter=" + reporter + "]";
	}

}
