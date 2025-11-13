package com.dealer.service;

import com.dealer.entity.Payment;
import com.dealer.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;

@Service
public class PaymentService {
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    public Payment initiatePayment(Payment payment) {
        Payment savedPayment = paymentRepository.save(payment);
        processPaymentAsync(savedPayment.getId());
        return savedPayment;
    }
    
    @Async
    public CompletableFuture<Void> processPaymentAsync(Long paymentId) {
        try {
            Thread.sleep(5000); // Simulate 5-second delay
            Payment payment = paymentRepository.findById(paymentId).orElse(null);
            if (payment != null) {
                payment.setStatus(Payment.PaymentStatus.SUCCESS);
                payment.setUpdatedAt(LocalDateTime.now());
                paymentRepository.save(payment);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return CompletableFuture.completedFuture(null);
    }
}