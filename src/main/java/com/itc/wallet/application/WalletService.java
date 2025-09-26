package com.itc.wallet.application;

import com.itc.wallet.domain.OperationType;
import com.itc.wallet.domain.Wallet;
import com.itc.wallet.domain.WalletRepository;
import com.itc.wallet.domain.exception.InsufficientFundsException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.NoSuchElementException;
import java.util.UUID;

@Service
public class WalletService {

    private final WalletRepository wallets;

    public WalletService(WalletRepository wallets) {
        this.wallets = wallets;
    }

    @Transactional
    public Wallet processOperation(UUID walletId, OperationType type, BigDecimal amount) {
        int updated = switch (type) {
            case DEPOSIT -> wallets.deposit(walletId, amount);
            case WITHDRAW -> wallets.withdraw(walletId, amount);
        };

        if (updated == 0) {
            boolean exists = wallets.exists(walletId);
            if (!exists) {
                throw new NoSuchElementException("Wallet not found: " + walletId);
            }

            if (type == OperationType.WITHDRAW) {
                throw new InsufficientFundsException("Insufficient funds");
            } else {
                return wallets.findById(walletId)
                        .orElseThrow(() -> new NoSuchElementException("Wallet not found after update: " + walletId));
            }
        }

        return wallets.findById(walletId)
                .orElseThrow(() -> new NoSuchElementException("Wallet not found after update: " + walletId));
    }

    @Transactional(readOnly = true)
    public Wallet getBalance(UUID walletId) {
        return wallets.findById(walletId)
                .orElseThrow(() -> new NoSuchElementException("Wallet not found: " + walletId));
    }
}

