package com.bugtrail.exception;

public class NotLoggedInException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public NotLoggedInException(String msg) {
		super(msg);
	}

}
