package com.project.restaurantMicroservice.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class menuItemRequestDto implements Serializable {
    @NotBlank
    private String name;

    private String description;

    @NotNull(message = "price cannot be null")
    @Positive(message = "the price should always be greater than 0")
    private Double price;

    private Boolean isAvailable;

    private Long restaurant_Id;
}
