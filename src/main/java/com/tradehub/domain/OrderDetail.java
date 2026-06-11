package com.tradehub.domain;

public class OrderDetail {

    private String ticker;
    private int quantity;
    private double pricePerShare;

    public OrderDetail(String ticker, int quantity, double pricePerShare) {
        if (ticker == null || ticker.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticker cannot be empty");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }
        if (pricePerShare <= 0) {
            throw new IllegalArgumentException("Price per share must be greater than zero");
        }

        this.ticker = ticker;
        this.quantity = quantity;
        this.pricePerShare = pricePerShare;
    }

    public String getTicker() {
        return ticker;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPricePerShare() {
        return pricePerShare;
    }

    public double getTotalAmount() {
        return quantity * pricePerShare;
    }
}
