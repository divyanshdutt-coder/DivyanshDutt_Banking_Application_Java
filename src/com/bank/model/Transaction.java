package com.bank.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final String transactionId;
    private final LocalDateTime dateTime;
    private final TransactionType type;
    private final double amount;
    private final String description;
    private final double balanceAfter;

    public Transaction(String transactionId, TransactionType type, double amount,
                       String description, double balanceAfter) {
        this.transactionId = transactionId;
        this.dateTime = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.balanceAfter = balanceAfter;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return String.format(
            "%-8s %-20s %-20s %10.2f %12.2f  %s",
            transactionId,
            dateTime.format(formatter),
            type,
            amount,
            balanceAfter,
            description
        );
    }
}
