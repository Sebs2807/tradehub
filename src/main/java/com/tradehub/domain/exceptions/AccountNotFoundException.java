package com.tradehub.domain.exceptions;

public class AccountNotFoundException extends Exception {
	private static final String message = "Account not found";

	public AccountNotFoundException() {
		super(message);
	}
}
