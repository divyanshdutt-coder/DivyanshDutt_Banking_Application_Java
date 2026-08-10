package com.bank.service;

import com.bank.model.Account;
import com.bank.model.Transaction;
import com.bank.model.TransactionType;
import com.bank.repository.AccountRepository;
import com.bank.util.IdGenerator;

import java.util.List;

public class BankService {
    private final AccountRepository accountRepository;

    public BankService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(String customerName, String phone, String pin) {
        validateName(customerName);
        validatePhone(phone);
        validatePin(pin);

        String accountNumber = IdGenerator.nextAccountNumber();
        Account account = new Account(accountNumber, customerName.trim(), phone.trim(), pin, 0.0);
        accountRepository.save(account);
        return account;
    }

    public Account login(String accountNumber, String pin) {
        if (accountNumber == null || pin == null) {
            return null;
        }

        Account account = accountRepository.findByAccountNumber(accountNumber.trim());
        if (account != null && account.matchesPin(pin.trim())) {
            return account;
        }
        return null;
    }

    public void deposit(String accountNumber, double amount) {
        validateAmount(amount);

        Account account = getRequiredAccount(accountNumber);
        account.deposit(amount);

        addTransaction(account, TransactionType.DEPOSIT, amount,
                "Cash deposited");
    }

    public void withdraw(String accountNumber, double amount) {
        validateAmount(amount);

        Account account = getRequiredAccount(accountNumber);
        account.withdraw(amount);

        addTransaction(account, TransactionType.WITHDRAWAL, amount,
                "Cash withdrawn");
    }

    public void transfer(String senderNumber, String receiverNumber, double amount) {
        validateAmount(amount);

        if (senderNumber.equals(receiverNumber)) {
            throw new IllegalArgumentException("Sender and receiver cannot be the same.");
        }

        Account sender = getRequiredAccount(senderNumber);
        Account receiver = getRequiredAccount(receiverNumber);

        sender.withdraw(amount);
        receiver.deposit(amount);

        addTransaction(sender, TransactionType.TRANSFER_SENT, amount,
                "Transfer to account " + receiverNumber);

        addTransaction(receiver, TransactionType.TRANSFER_RECEIVED, amount,
                "Transfer from account " + senderNumber);
    }

    public List<Transaction> getTransactions(String accountNumber) {
        return getRequiredAccount(accountNumber).getTransactions();
    }

    public Account getAccount(String accountNumber) {
        return getRequiredAccount(accountNumber);
    }

    private Account getRequiredAccount(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Account not found.");
        }
        return account;
    }

    private void addTransaction(Account account, TransactionType type,
                                 double amount, String description) {
        Transaction transaction = new Transaction(
                IdGenerator.nextTransactionId(),
                type,
                amount,
                description,
                account.getBalance()
        );
        account.addTransaction(transaction);
    }

    private void validateAmount(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    private void validateName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
    }

    private void validatePhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Phone must contain exactly 10 digits.");
        }
    }

    private void validatePin(String pin) {
        if (pin == null || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
        }
    }
}
