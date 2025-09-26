package com.itc.wallet.adapter.rest.dto;

import com.itc.wallet.domain.Wallet;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.RoundingMode;
import java.util.UUID;

public record WalletResponseDto(
        @Schema(description = "ID кошелька") UUID walletId,
        @Schema(description = "Баланс после операции") String balance,
        String currency
) {
    public static WalletResponseDto from(Wallet wallet) {
        return new WalletResponseDto(
                wallet.id(),
                wallet.balance().setScale(2, RoundingMode.HALF_UP).toPlainString(),
                wallet.currency().getCurrencyCode()
        );
    }
}
