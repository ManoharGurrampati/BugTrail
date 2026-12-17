package com.bugtrail.model;

import java.time.LocalDateTime;

import com.bugtrail.enumeration.BugStatus;

public class BugStatusChange {
//	These field set to non-final fields because these is database-generated and unset for new objects.
	private int serialNo;
	private final int bugId;
	private final BugStatus status;
	private final String assignedTo;
	private final String changedBy;
//	These field set to non-final fields because these is database-generated and unset for new objects.
	private LocalDateTime changedAt;

	public BugStatusChange(int serialNo, int bugId, BugStatus status, String assignedTo, String changedBy,
			LocalDateTime changedAt) {
		this.serialNo = serialNo;
		this.bugId = bugId;
		this.status = status;
		this.assignedTo = assignedTo;
		this.changedBy = changedBy;
		this.changedAt = changedAt;
	}

	public BugStatusChange(int bugId, BugStatus status, String assignedTo, String changedBy) {
		this.bugId = bugId;
		this.status = status;
		this.assignedTo = assignedTo;
		this.changedBy = changedBy;
	}

	public int getSerialNo() {
		return serialNo;
	}

	public int getBugId() {
		return bugId;
	}

	public BugStatus getStatus() {
		return status;
	}

	public String getAssignedTo() {
		return assignedTo;
	}

	public String getChangedBy() {
		return changedBy;
	}

	public LocalDateTime getChangedAt() {
		return changedAt;
	}

	@Override
	public String toString() {
		return "BugStatusChange [serialNo=" + serialNo + ", bugId=" + bugId + ", status=" + status + ", assignedTo="
				+ assignedTo + ", changedBy=" + changedBy + ", changedAt=" + changedAt + "]";
	}

}
