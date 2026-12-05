package com.project.orderMicroservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class restaurantResponseDto implements Serializable {
    private Long id;

    private Long ownerId;

    private String name;

    private String address;

    private Long contactNumber;

    private Boolean isOpen;
}
