package com.example.payment.service;

import com.example.payment.entity.Payment;
import com.example.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository repository;

    public Payment pay(Long orderId, Double amount) {

        Payment payment = Payment.builder()
                .orderId(orderId)
                .amount(amount)
                .status("SUCCESS")
                .build();

        return repository.save(payment);
    }
}
