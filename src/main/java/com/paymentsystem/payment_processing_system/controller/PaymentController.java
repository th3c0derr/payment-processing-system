package com.paymentsystem.payment_processing_system.controller;

import com.paymentsystem.payment_processing_system.dto.CreatePaymentRequest;
import com.paymentsystem.payment_processing_system.dto.PaymentResponse;
import com.paymentsystem.payment_processing_system.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PaymentResponse createPayment(
        @Valid @RequestBody
        CreatePaymentRequest request) {
        return paymentService.createPayment(request);
    }

    @GetMapping("/{reference}")
    public PaymentResponse getPayment(
            @PathVariable String reference){
        return paymentService.getPaymentByReference(reference);
    }
}
