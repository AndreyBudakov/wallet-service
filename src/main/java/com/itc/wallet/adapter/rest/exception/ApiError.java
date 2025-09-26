package com.itc.wallet.adapter.rest.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(description="Стандартная ошибка API")
public record ApiError(String code, String message, Instant timestamp) {}
