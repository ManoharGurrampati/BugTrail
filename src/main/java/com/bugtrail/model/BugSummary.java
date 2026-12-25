package com.bugtrail.model;

import com.bugtrail.enumeration.BugPriority;
import com.bugtrail.enumeration.BugStatus;

public class BugSummary {
	private int bugId;
	private String title;
	private BugPriority priority;
	private BugStatus status;
	private String assignedTo;

	public BugSummary(int bugId, String title, BugPriority priority, BugStatus status, String assignedTo) {
		this.bugId = bugId;
		this.title = title;
		this.priority = priority;
		this.status = status;
		this.assignedTo = assignedTo;
	}

	public BugSummary() {

	}

	public int getBugId() {
		return bugId;
	}

	public String getTitle() {
		return title;
	}

	public BugPriority getPriority() {
		return priority;
	}

	public BugStatus getStatus() {
		return status;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

}
