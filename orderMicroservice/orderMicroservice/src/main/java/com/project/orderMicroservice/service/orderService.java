package com.project.orderMicroservice.service;

import com.project.orderMicroservice.dto.orderRequestDto;
import com.project.orderMicroservice.dto.orderResponseDto;
import com.project.orderMicroservice.model.orderStatus;

import java.util.List;

public interface orderService {
    public List<orderResponseDto> getAll(String role);
    public orderResponseDto getOrderById(Long id,Long userId, String role);
    public List<orderResponseDto> getOrderByUserId(Long id,Long userId,String role);
    public  orderResponseDto updateOrder(Long id,orderRequestDto dto,Long userId,String role );
    public  orderResponseDto updateOrderStatus(Long id , Long userId, String role, orderStatus status);
    public orderResponseDto placeOrder(orderRequestDto dto,Long UserId,String role);
    public String deleteOrder(Long id,Long UserId,String role);
}
