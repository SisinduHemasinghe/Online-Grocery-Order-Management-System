package com.grocery.grocerymanagement.payment.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long orderId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Double amount;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    @Column
    private LocalDateTime paymentDate;

    @Column
    private String transactionId;

    @Column
    private String cardHolderName;

    public enum PaymentStatus {
        PENDING, COMPLETED, FAILED, REFUNDED
    }

    public enum PaymentMethod {
        CREDIT_CARD, DEBIT_CARD, CASH_ON_DELIVERY, ONLINE_TRANSFER
    }

    @PrePersist
    public void prePersist() {
        this.paymentDate = LocalDateTime.now();
        this.status = PaymentStatus.PENDING;
        this.transactionId = "TXN" + System.currentTimeMillis();
    }
}