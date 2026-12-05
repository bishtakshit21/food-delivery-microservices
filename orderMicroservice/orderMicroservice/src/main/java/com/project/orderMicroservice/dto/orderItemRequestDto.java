package com.project.orderMicroservice.dto;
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
public class orderItemRequestDto implements Serializable {
    @NotNull
    private Long menuItemId;
    @Positive
    private Long quantity;
}
