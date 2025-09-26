package com.itc.wallet.adapter.persistiance;

import com.itc.wallet.domain.Wallet;
import com.itc.wallet.domain.WalletRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Component
public class WalletRepositoryAdapter implements WalletRepository {

    private final JpaWalletRepository jpa;
    private final WalletMapper mapper;

    public WalletRepositoryAdapter(JpaWalletRepository jpa, WalletMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public boolean exists(UUID id) {
        return jpa.existsById(id);
    }

    @Override
    public int deposit(UUID id, BigDecimal amount) {
        return jpa.deposit(id, amount);
    }

    @Override
    public int withdraw(UUID id, BigDecimal amount) {
        return jpa.withdraw(id, amount);
    }

    @Override
    public Optional<Wallet> findById(UUID id) {
        return jpa.findById(id).map(mapper::toDomain);
    }
}


