package com.bugtrail.model;

import java.time.LocalDateTime;

public class Comment {
//	These field set to non-final fields because these is database-generated and unset for new objects.
	private int commentId;
	private final int bugId;
	private final String username;
	private final String commentText;
//	These field set to non-final fields because these is database-generated and unset for new objects.
	private LocalDateTime commentedAt;

	public Comment(int commentId, int bugId, String username, String commentText, LocalDateTime commentedAt) {
		this.commentId = commentId;
		this.bugId = bugId;
		this.username = username;
		this.commentText = commentText;
		this.commentedAt = commentedAt;
	}

	public Comment(int bugId, String username, String commentText) {
		this.bugId = bugId;
		this.username = username;
		this.commentText = commentText;
	}

	@Override
	public String toString() {
		return "Comment [commentId=" + commentId + ", bugId=" + bugId + ", username=" + username + ", commentText="
				+ commentText + ", commentedAt=" + commentedAt + "]";
	}

	public int getCommentId() {
		return commentId;
	}

	public int getBugId() {
		return bugId;
	}

	public String getUsername() {
		return username;
	}

	public String getCommentText() {
		return commentText;
	}

	public LocalDateTime getCommentedAt() {
		return commentedAt;
	}

}
