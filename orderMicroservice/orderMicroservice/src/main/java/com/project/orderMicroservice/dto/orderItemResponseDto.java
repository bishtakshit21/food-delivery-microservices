package com.project.orderMicroservice.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class orderItemResponseDto implements Serializable {
    private Long id;
    private Long menuItemId;
    private String menuItemName;
    private Long quantity;
    private Double price;
    private Long order_id;

}
