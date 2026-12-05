package com.project.orderMicroservice.service;

import com.project.orderMicroservice.client.restaurantClient;
import com.project.orderMicroservice.dto.orderItemResponseDto;
import com.project.orderMicroservice.dto.orderResponseDto;
import com.project.orderMicroservice.dto.restaurantResponseDto;
import com.project.orderMicroservice.model.order;
import com.project.orderMicroservice.model.orderItem;
import com.project.orderMicroservice.repository.orderItemRepo;
import com.project.orderMicroservice.repository.orderRepo;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class orderCacheHelper {
    private orderRepo orderRepo;
    private orderItemRepo orderItemRepo;
    public orderCacheHelper (orderRepo orderRepo,orderItemRepo orderItemRepo){
        this.orderRepo=orderRepo;
        this.orderItemRepo=orderItemRepo;
    }
@Cacheable(value = "order" , key = "#id")
    public orderResponseDto getOrderById(Long id) {
        order order=orderRepo.findById(id).orElseThrow(()->new RuntimeException("the order you are trying to find does not exist"));
        return mapToResponse(order);
    }

@Cacheable(value = "orderr", key = "#id")
    public List<orderResponseDto> getOrderByUserId(Long id) {
        return orderRepo.findByUserId(id).stream().map(this::mapToResponse).toList();
    }

    public orderResponseDto mapToResponse(order order){
        orderResponseDto dto =new orderResponseDto();
        dto.setId(order.getId());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setRestaurantId(order.getRestaurantId());
        dto.setStatus(order.getStatus());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setUserId(order.getUserId());
        dto.setItems(orderItemRepo.findByOrderId(order.getId()).stream().map(this::maptoitemResponse).toList());
        return dto;
    }
    public orderItemResponseDto maptoitemResponse(orderItem orderItem){
        orderItemResponseDto dto1 =new orderItemResponseDto();
        dto1.setId(orderItem.getId());
        dto1.setMenuItemId(orderItem.getMenuItemId());
        dto1.setMenuItemName(orderItem.getMenuItemName());
        dto1.setOrder_id(orderItem.getOrder().getId());
        dto1.setPrice(orderItem.getPrice());
        dto1.setQuantity(orderItem.getQuantity());
        return dto1;
    }
}
