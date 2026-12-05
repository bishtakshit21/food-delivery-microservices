package com.project.restaurantMicroservice.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class menuItem implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    private Double price;

    private Boolean isAvailable;

    @ManyToOne
    @JoinColumn(name = "restaurant_Id")
    @JsonIgnore
    private restaurant restaurant;

    public menuItem(String name, String description, Double price, Boolean isAvailable, restaurant restaurant) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.isAvailable = isAvailable;
        this.restaurant = restaurant;
    }
}
