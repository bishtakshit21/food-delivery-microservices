package com.project.restaurantMicroservice.service;

import com.project.restaurantMicroservice.dtos.restaurantRequestDto;
import com.project.restaurantMicroservice.dtos.restaurantResponseDto;

import java.util.List;


public interface restaurantService {
    public List<restaurantResponseDto> getAll();
    public restaurantResponseDto getRestaurantById(Long id);
    public restaurantResponseDto createRestaurant(String role,restaurantRequestDto dto);
    public restaurantResponseDto updateRestaurant(Long UserId,String role,Long id,restaurantRequestDto dto);
    public String deleteRestaurant(Long UserId,String role,Long restaurantId);

}
