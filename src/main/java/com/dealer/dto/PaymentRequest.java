package com.dealer.dto;

import com.dealer.entity.Payment.PaymentMethod;
import java.math.BigDecimal;

public class PaymentRequest {
    private Long dealerId;
    private BigDecimal amount;
    private PaymentMethod method;
    
    // Constructors
    public PaymentRequest() {}
    
    public PaymentRequest(Long dealerId, BigDecimal amount, PaymentMethod method) {
        this.dealerId = dealerId;
        this.amount = amount;
        this.method = method;
    }
    
    // Getters and Setters
    public Long getDealerId() { return dealerId; }
    public void setDealerId(Long dealerId) { this.dealerId = dealerId; }
    
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    
    public PaymentMethod getMethod() { return method; }
    public void setMethod(PaymentMethod method) { this.method = method; }
}