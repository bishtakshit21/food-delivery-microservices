package com.project.orderMicroservice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
public class order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double totalAmount;

    private Long userId;

    private Long restaurantId;

    private LocalDate createdAt;

    @Enumerated(EnumType.STRING)
    private orderStatus status;

    public order(Double totalAmount, Long userId, Long restaurantId, LocalDate createdAt, orderStatus status) {
        this.totalAmount = totalAmount;
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.createdAt = createdAt;
        this.status = status;
    }
}
