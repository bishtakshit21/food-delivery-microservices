package com.project.orderMicroservice.dto;
import com.project.orderMicroservice.model.orderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class orderResponseDto implements Serializable {
    private Long id;

    private Double totalAmount;

    private Long userId;

    private Long restaurantId;

    private LocalDate createdAt;

    private orderStatus status;

    private List<orderItemResponseDto> items;
}
