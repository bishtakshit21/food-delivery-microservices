package com.project.orderMicroservice.client;

import com.project.orderMicroservice.dto.menuItemResponseDto;
import com.project.orderMicroservice.dto.restaurantResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "restaurantMicroservice")
public interface restaurantClient {
    @GetMapping("/MenuItem/getMenuItemById/{id}")
    menuItemResponseDto getMenuItemById(@PathVariable Long id);
    @GetMapping("/restaurant/{id}")
    restaurantResponseDto getById(@PathVariable Long id);
}
