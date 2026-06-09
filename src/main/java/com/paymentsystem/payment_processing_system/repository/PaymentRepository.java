package com.paymentsystem.payment_processing_system.repository;

import com.paymentsystem.payment_processing_system.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository extends JpaRepository<Payment, UUID> {
    Optional<Payment> findByTransactionReference(
            String transactionReference);
}
