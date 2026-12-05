package com.project.restaurantMicroservice.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class restaurant implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long ownerId;

    private String name;

    private String address;

    private Long contactNumber;

    private Boolean isOpen;

    public restaurant(String name, String address, Long contactNumber, Boolean isOpen, List<menuItem> menuItems) {
        this.name = name;
        this.address = address;
        this.contactNumber = contactNumber;
        this.isOpen = isOpen;
    }
}
