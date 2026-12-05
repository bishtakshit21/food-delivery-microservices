package com.project.orderMicroservice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class orderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long menuItemId;
    private String menuItemName;
    private Long quantity;
    private double price;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private order order;

}
