package com.tradehub.domain.exceptions;

public class DuplicateTransactionException extends Exception {
	private static final String message = "Duplicate transaction detected";

	public DuplicateTransactionException() {
		super(message);
	}
}
