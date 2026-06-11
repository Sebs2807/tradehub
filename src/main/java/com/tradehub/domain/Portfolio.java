package com.tradehub.domain;

import java.util.HashMap;

import com.tradehub.domain.exceptions.InsufficientQuantityException;

public class Portfolio {
	private HashMap<String, Integer> stocks = new HashMap<>();

	public Integer getStockQuantity(String ticker) {
		Integer quantity = stocks.get(ticker);
		return quantity != null ? quantity : 0;
	}

	public void decreaseStockQuantity(String ticker, int quantity) throws InsufficientQuantityException {
		if (quantity <= 0) {
			throw new IllegalArgumentException("Quantity must be greater than zero");
		}

		Integer currentQuantity = stocks.get(ticker);

		if (currentQuantity == null || currentQuantity < quantity) {
			throw new InsufficientQuantityException();
		}

		stocks.put(ticker, currentQuantity - quantity);
	}

	public void increaseStockQuantity(String ticker, int quantity) {
		if (quantity <= 0) {
			throw new IllegalArgumentException("Quantity must be greater than zero");
		}

		Integer currentQuantity = stocks.get(ticker);

		if(currentQuantity == null) {
			currentQuantity = 0;
		}
		
		stocks.put(ticker, currentQuantity + quantity);
	}
}
