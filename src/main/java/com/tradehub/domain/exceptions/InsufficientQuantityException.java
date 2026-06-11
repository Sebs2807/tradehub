package com.tradehub.domain.exceptions;


public class InsufficientQuantityException extends Exception {
	private static final String message = "Not enough stock to sell";

	public InsufficientQuantityException() {
		super(message);
	}
}
