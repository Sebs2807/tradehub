package com.tradehub.domain;

public class Account {
	private String id;
	private String ownerName;
	private double balance;
	private Portfolio portfolio;

	public Account(String id, String ownerName, double balance) {
		this.id = id;
		this.ownerName = ownerName;
		this.balance = balance;
		this.portfolio = new Portfolio();
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public Portfolio getPortfolio() {
		return portfolio;
	}

	public void setPortfolio(Portfolio portfolio) {
		this.portfolio = portfolio;
	}
}
