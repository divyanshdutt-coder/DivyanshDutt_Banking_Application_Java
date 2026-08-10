package com.bank.repository;

import com.bank.model.Account;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class AccountRepository {
    private final Map<String, Account> accounts = new LinkedHashMap<>();

    public void save(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }

    public Account findByAccountNumber(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public boolean exists(String accountNumber) {
        return accounts.containsKey(accountNumber);
    }

    public Collection<Account> findAll() {
        return accounts.values();
    }
}
