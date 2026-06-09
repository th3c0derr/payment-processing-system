package com.paymentsystem.payment_processing_system.exception;

public class PaymentNotFoundException extends RuntimeException {

    public PaymentNotFoundException(String reference){
        super("Payment not found: " + reference);
    }
}
