package com.tradehub.service;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.tradehub.domain.Account;
import com.tradehub.domain.Order;
import com.tradehub.domain.enums.OrderType;
import com.tradehub.domain.exceptions.AccountNotFoundException;
import com.tradehub.domain.exceptions.DuplicateTransactionException;
import com.tradehub.domain.exceptions.InsufficientFundsException;
import com.tradehub.domain.exceptions.InsufficientQuantityException;

public class OrderService {
	private static final double comission = 2.0;
	private Map<String, Account> accounts;
	private Set<String> processedOrders = new HashSet<>();

	public OrderService(Map<String, Account> accounts) {
		this.accounts = accounts;
	}

	public void processOrder(Order order) throws InsufficientFundsException, InsufficientQuantityException, AccountNotFoundException, DuplicateTransactionException {
		if (order == null) {
			throw new IllegalArgumentException("Order cannot be null");
		}
		if (order.getOrderType() == null) {
			throw new IllegalArgumentException("Order type cannot be null");
		}
		if (order.getOrderDetail() == null) {
			throw new IllegalArgumentException("Order detail cannot be null");
		}

		String transactionKey = buildTransactionKey(order);
		if (processedOrders.contains(transactionKey)) {
			throw new DuplicateTransactionException();
		}

		if(order.getOrderType() == OrderType.BUY) {
			processBuyOrder(order);
		}
		else if(order.getOrderType() == OrderType.SELL) {
			processSellOrder(order);
		}

		processedOrders.add(transactionKey);
	}

	private String buildTransactionKey(Order order) {
		return order.getAccountId()
				+ "_"
				+ order.getTransactionId()
				+ "_"
				+ order.getOrderType();
	}

	private void processBuyOrder(Order order) throws InsufficientFundsException, AccountNotFoundException {
		double totalOrderCost = order.getOrderDetail().getTotalAmount();
		double finalCost = totalOrderCost + comission;
		Account account = accounts.get(order.getAccountId());
		if(account == null) {
			throw new AccountNotFoundException();
		}
		if(account.getBalance() < finalCost) {
			throw new InsufficientFundsException();
		}
		account.setBalance(account.getBalance() - finalCost);
		account.getPortfolio().increaseStockQuantity(order.getOrderDetail().getTicker(), order.getOrderDetail().getQuantity());	
	}

	private void processSellOrder(Order order) throws InsufficientQuantityException, AccountNotFoundException{
		Account account = accounts.get(order.getAccountId());
		if(account == null) {
			throw new AccountNotFoundException();
		}
		account.getPortfolio().decreaseStockQuantity(order.getOrderDetail().getTicker(), order.getOrderDetail().getQuantity());
		double revenue = order.getOrderDetail().getTotalAmount() - comission;
		account.setBalance(account.getBalance() + revenue);
	}
}
