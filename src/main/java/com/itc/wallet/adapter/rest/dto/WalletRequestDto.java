package com.itc.wallet.adapter.rest.dto;


import com.itc.wallet.domain.OperationType;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

public record WalletRequestDto(
        @Schema(description = "ID кошелька")
        @NotNull UUID walletId,

        @Schema(description = "Тип операции: DEPOSIT или WITHDRAW")
        @NotNull OperationType operationType,

        @Schema(description = "Сумма операции")
        @Positive BigDecimal amount
) {}
