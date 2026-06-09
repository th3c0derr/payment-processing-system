package com.paymentsystem.payment_processing_system.service;

import com.paymentsystem.payment_processing_system.dto.CreatePaymentRequest;
import com.paymentsystem.payment_processing_system.dto.PaymentResponse;

public interface PaymentService {

    PaymentResponse createPayment(CreatePaymentRequest request);

    PaymentResponse getPaymentByReference(String transactionReference);
}
