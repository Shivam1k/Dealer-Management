package com.dealer.controller;

import com.dealer.dto.PaymentRequest;
import com.dealer.entity.Payment;
import com.dealer.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    @PostMapping("/initiate")
    public ResponseEntity<Payment> initiatePayment(@RequestBody PaymentRequest request) {
        Payment payment = new Payment(request.getDealerId(), request.getAmount(), request.getMethod());
        Payment initiatedPayment = paymentService.initiatePayment(payment);
        return ResponseEntity.ok(initiatedPayment);
    }
}