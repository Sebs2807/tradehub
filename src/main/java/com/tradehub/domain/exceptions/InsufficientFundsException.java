package com.tradehub.domain.exceptions;


public class InsufficientFundsException extends Exception {
	private static final String message = "Not enough funds to buy";

	public InsufficientFundsException() {
		super(message);
	}
}
