package com.itc.wallet.adapter.persistiance;

import com.itc.wallet.domain.Wallet;
import org.springframework.stereotype.Component;

import java.util.Currency;

@Component
public class WalletMapper {

    public Wallet toDomain(WalletEntity e) {
        if (e == null) return null;
        return new Wallet(
                e.getId(),
                e.getBalance(),
                Currency.getInstance(e.getCurrency())
        );
    }

    public WalletEntity toEntity(Wallet w) {
        if (w == null) return null;
        return new WalletEntity(
                w.id(),
                w.balance(),
                w.currency().getCurrencyCode()
        );
    }
}

