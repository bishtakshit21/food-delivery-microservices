package com.project.restaurantMicroservice.dtos;

import com.project.restaurantMicroservice.entity.menuItem;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class restaurantRequestDto implements Serializable {
    @NotBlank
    private String name;

    private Long ownerId;

    private String address;

    private Long contactNumber;

    private Boolean isOpen;
}
