package com.demo.ss6_b3;

public record TransferResponse(
        String transactionId,
        String status, // "SUCCESS" hoặc "FAILED"
        String message
) {}
