package com.itc.wallet.domain;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.Objects;
import java.util.UUID;

public record Wallet(UUID id, BigDecimal balance, Currency currency) {

    public Wallet(UUID id, BigDecimal balance, Currency currency) {
        this.id = Objects.requireNonNull(id, "Wallet ID must not be null");
        this.balance = validateBalance(balance);
        this.currency = Objects.requireNonNull(currency, "Currency must not be null");
    }

    private static BigDecimal validateBalance(BigDecimal balance) {
        if (balance == null) {
            throw new IllegalArgumentException("Balance must not be null");
        }
        if (balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance must be >= 0");
        }
        return balance;
    }

    public Wallet deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit amount must be > 0");
        }
        return new Wallet(id, balance.add(amount), currency);
    }

    public Wallet withdraw(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be > 0");
        }
        if (balance.compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        return new Wallet(id, balance.subtract(amount), currency);
    }
}


