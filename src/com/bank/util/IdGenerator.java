package com.bank.util;

import java.util.concurrent.atomic.AtomicInteger;

public final class IdGenerator {
    private static final AtomicInteger ACCOUNT_COUNTER = new AtomicInteger(100000);
    private static final AtomicInteger TRANSACTION_COUNTER = new AtomicInteger(1000);

    private IdGenerator() {
    }

    public static String nextAccountNumber() {
        return String.valueOf(ACCOUNT_COUNTER.incrementAndGet());
    }

    public static String nextTransactionId() {
        return "TX" + TRANSACTION_COUNTER.incrementAndGet();
    }
}
