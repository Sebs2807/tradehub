package com.tradehub.service;

import java.util.HashMap;
import java.util.Map;

import com.tradehub.domain.Account;
import com.tradehub.domain.Order;
import com.tradehub.domain.OrderDetail;
import com.tradehub.domain.enums.OrderType;
import com.tradehub.domain.exceptions.DuplicateTransactionException;
import com.tradehub.domain.exceptions.InsufficientFundsException;

import junit.framework.TestCase;

public class OrderServiceTest extends TestCase {
	private Account accountA;
	private Account accountB;
	private OrderService orderService;

	protected void setUp() {
		accountA = new Account("A", "Account A", 100);
		accountB = new Account("B", "Account B", 100);

		Map<String, Account> accounts = new HashMap<String, Account>();
		accounts.put(accountA.getId(), accountA);
		accounts.put(accountB.getId(), accountB);

		orderService = new OrderService(accounts);
	}

	public void testSuccessfulBuy() throws Exception {
		orderService.processOrder(buildOrder("A", "TX-100", OrderType.BUY, "AAPL", 1, 10));

		assertEquals(88.0, accountA.getBalance(), 0.001);
		assertEquals(1, accountA.getPortfolio().getStockQuantity("AAPL").intValue());
	}

	public void testDuplicateTransactionIsRejectedAndBalanceRemainsSafe() throws Exception {
		orderService.processOrder(buildOrder("A", "TX-100", OrderType.BUY, "AAPL", 1, 10));

		try {
			orderService.processOrder(buildOrder("A", "TX-100", OrderType.BUY, "AAPL", 1, 10));
			fail("Expected duplicate transaction to be rejected");
		} catch (DuplicateTransactionException exception) {
			assertEquals("Duplicate transaction detected", exception.getMessage());
		}

		assertEquals(88.0, accountA.getBalance(), 0.001);
		assertEquals(1, accountA.getPortfolio().getStockQuantity("AAPL").intValue());
	}

	public void testSameTransactionIdWithDifferentTypeIsAllowed() throws Exception {
		orderService.processOrder(buildOrder("A", "TX-100", OrderType.BUY, "AAPL", 1, 10));
		orderService.processOrder(buildOrder("A", "TX-100", OrderType.SELL, "AAPL", 1, 15));

		assertEquals(101.0, accountA.getBalance(), 0.001);
		assertEquals(0, accountA.getPortfolio().getStockQuantity("AAPL").intValue());
	}

	public void testInsufficientFundsFailureKeepsBalanceIntact() throws Exception {
		try {
			orderService.processOrder(buildOrder("B", "TX-200", OrderType.BUY, "TSLA", 100, 10));
			fail("Expected insufficient funds exception");
		} catch (InsufficientFundsException exception) {
			assertEquals("Not enough funds to buy", exception.getMessage());
		}

		assertEquals(100.0, accountB.getBalance(), 0.001);
		assertEquals(0, accountB.getPortfolio().getStockQuantity("TSLA").intValue());
	}

	public void testNewAccountsStartWithZeroShares() {
		assertEquals(0, accountA.getPortfolio().getStockQuantity("AAPL").intValue());
		assertEquals(0, accountB.getPortfolio().getStockQuantity("TSLA").intValue());
	}

	public void testOrderDetailRejectsNegativeQuantity() {
		try {
			new OrderDetail("AAPL", -1, 10);
			fail("Expected negative quantity to be rejected");
		} catch (IllegalArgumentException exception) {
			assertEquals("Quantity must be greater than zero", exception.getMessage());
		}
	}

	public void testOrderDetailRejectsNegativePrice() {
		try {
			new OrderDetail("AAPL", 1, -10);
			fail("Expected negative price to be rejected");
		} catch (IllegalArgumentException exception) {
			assertEquals("Price per share must be greater than zero", exception.getMessage());
		}
	}

	public void testOrderDetailRejectsEmptyTicker() {
		try {
			new OrderDetail(" ", 1, 10);
			fail("Expected empty ticker to be rejected");
		} catch (IllegalArgumentException exception) {
			assertEquals("Ticker cannot be empty", exception.getMessage());
		}
	}

	public void testProcessOrderRejectsNullOrder() throws Exception {
		try {
			orderService.processOrder(null);
			fail("Expected null order to be rejected");
		} catch (IllegalArgumentException exception) {
			assertEquals("Order cannot be null", exception.getMessage());
		}
	}

	public void testProcessOrderRejectsMissingOrderType() throws Exception {
		Order order = buildOrder("A", "TX-300", OrderType.BUY, "AAPL", 1, 10);
		order.setOrderType(null);

		try {
			orderService.processOrder(order);
			fail("Expected missing order type to be rejected");
		} catch (IllegalArgumentException exception) {
			assertEquals("Order type cannot be null", exception.getMessage());
		}
	}

	private Order buildOrder(String accountId, String transactionId, OrderType orderType, String ticker, int quantity,
			double pricePerShare) {
		Order order = new Order();
		order.setAccountId(accountId);
		order.setTransactionId(transactionId);
		order.setOrderType(orderType);
		order.setOrderDetail(new OrderDetail(ticker, quantity, pricePerShare));
		return order;
	}
}
