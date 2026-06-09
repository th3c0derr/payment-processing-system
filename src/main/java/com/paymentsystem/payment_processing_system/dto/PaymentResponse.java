package com.paymentsystem.payment_processing_system.dto;

import com.paymentsystem.payment_processing_system.enums.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentResponse(
   String transactionReference,
   BigDecimal amount,
   String currency,
   String merchant,
   PaymentStatus status,
   LocalDateTime createdAt
) {}
