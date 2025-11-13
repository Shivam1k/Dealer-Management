package com.dealer.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "vehicles")
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private Long dealerId;
    
    @Column(nullable = false)
    private String model;
    
    @Column(nullable = false)
    private BigDecimal price;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;
    
    public enum Status {
        AVAILABLE, SOLD
    }
    
    // Constructors
    public Vehicle() {}
    
    public Vehicle(Long dealerId, String model, BigDecimal price, Status status) {
        this.dealerId = dealerId;
        this.model = model;
        this.price = price;
        this.status = status;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getDealerId() { return dealerId; }
    public void setDealerId(Long dealerId) { this.dealerId = dealerId; }
    
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
}