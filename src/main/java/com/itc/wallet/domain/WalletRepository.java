package com.itc.wallet.domain;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

public interface WalletRepository {

    boolean exists(UUID id);

    int deposit(UUID id, BigDecimal amount);

    int withdraw(UUID id, BigDecimal amount);

    Optional<Wallet> findById(UUID id);
}
