package com.paymentsystem.payment_processing_system.config;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Component
public class TransactionReferenceGenerator {
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.BASIC_ISO_DATE;

    public String generate(){
        String date = LocalDate.now().format(FORMATTER);

        String suffix = UUID.randomUUID()
                .toString()
                .substring(0, 8)
                .toUpperCase();

        return "PAY-" + date + "-" + suffix;
    }
}
