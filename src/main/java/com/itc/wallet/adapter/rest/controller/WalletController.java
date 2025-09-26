package com.itc.wallet.adapter.rest.controller;

import com.itc.wallet.adapter.rest.dto.WalletRequestDto;
import com.itc.wallet.adapter.rest.dto.WalletResponseDto;
import com.itc.wallet.application.WalletService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @PostMapping("/wallet")
    public ResponseEntity<WalletResponseDto> processOperation(@Valid @RequestBody WalletRequestDto request) {
        var w = walletService.processOperation(request.walletId(), request.operationType(), request.amount());
        return ResponseEntity.ok(WalletResponseDto.from(w));
    }

    @GetMapping("/wallets/{walletId}")
    public ResponseEntity<WalletResponseDto> getBalance(@PathVariable UUID walletId) {
        var w = walletService.getBalance(walletId);
        return ResponseEntity.ok(WalletResponseDto.from(w));
    }
}


