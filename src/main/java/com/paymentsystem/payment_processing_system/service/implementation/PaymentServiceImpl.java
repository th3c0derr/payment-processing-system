package com.paymentsystem.payment_processing_system.service.implementation;

import com.paymentsystem.payment_processing_system.config.TransactionReferenceGenerator;
import com.paymentsystem.payment_processing_system.dto.CreatePaymentRequest;
import com.paymentsystem.payment_processing_system.dto.PaymentResponse;
import com.paymentsystem.payment_processing_system.entity.Payment;
import com.paymentsystem.payment_processing_system.enums.PaymentStatus;
import com.paymentsystem.payment_processing_system.exception.PaymentNotFoundException;
import com.paymentsystem.payment_processing_system.repository.PaymentRepository;
import com.paymentsystem.payment_processing_system.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository paymentRepository;
    private final TransactionReferenceGenerator referenceGenerator;

    @Override
    public PaymentResponse createPayment(CreatePaymentRequest request){
        Payment payment = Payment.builder()
                .transactionReference(referenceGenerator.generate())
                .amount(request.amount())
                .currency(request.currency())
                .merchant(request.merchant())
                .status(PaymentStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        Payment savedPayment = paymentRepository.save(payment);

        return mapToResponse(savedPayment);
    }

    @Override
    public PaymentResponse getPaymentByReference(String transactionReference){
        Payment payment = paymentRepository
                .findByTransactionReference(transactionReference)
                .orElseThrow(() -> new PaymentNotFoundException(transactionReference));

        return mapToResponse(payment);
    }

    private PaymentResponse mapToResponse(Payment payment){
        return new PaymentResponse(
                payment.getTransactionReference(),
                payment.getAmount(),
                payment.getCurrency(),
                payment.getMerchant(),
                payment.getStatus(),
                payment.getCreatedAt()
        );
    }
}
