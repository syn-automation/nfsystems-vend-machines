package com.nfsystems.core.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Transaction {
    private String location;
    private LocalDateTime timestamp;
    private String transactionType; // (take, return, load, unload, refill, inventory)
    private String productName;
    private String partNumber;
    private int transactionQuantity;
    private int minimum;
    private int maximum;
    private String customerPartNumber;
    private String username;

    public Transaction(String location, LocalDateTime timestamp, String transactionType, String productName, String partNumber, int currentQuantity, int minimum, int maximum, String customerPartNumber, String username) {
        this.location = location;
        this.timestamp = timestamp;
        this.transactionType = transactionType;
        this.productName = productName;
        this.partNumber = partNumber;
        this.transactionQuantity = currentQuantity;
        this.minimum = minimum;
        this.maximum = maximum;
        this.customerPartNumber = customerPartNumber;
        this.username = username;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(String partNumber) {
        this.partNumber = partNumber;
    }

    public int getQuantity() {
        return transactionQuantity;
    }

    public void setQuantity(int currentQuantity) {
        this.transactionQuantity = currentQuantity;
    }

    public int getMinimum() {
        return minimum;
    }

    public void setMinimum(int minimum) {
        this.minimum = minimum;
    }

    public int getMaximum() {
        return maximum;
    }

    public void setMaximum(int maximum) {
        this.maximum = maximum;
    }

    public String getCustomerPartNumber() {
        return customerPartNumber;
    }

    public void setCustomerPartNumber(String customerPartNumber) {
        this.customerPartNumber = customerPartNumber;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Transaction that = (Transaction) o;
        return Objects.equals(timestamp, that.timestamp); // Compare based on a unique identifier like partNumber
    }

    @Override
    public int hashCode() {
        return Objects.hash(partNumber);
    }
}

