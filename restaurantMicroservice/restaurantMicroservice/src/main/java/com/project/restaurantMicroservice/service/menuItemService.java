package com.project.restaurantMicroservice.service;

import com.project.restaurantMicroservice.dtos.menuItemRequestDto;
import com.project.restaurantMicroservice.dtos.menuItemResponseDto;

import java.util.List;

public interface menuItemService {
    public List<menuItemResponseDto> getAll();
    public menuItemResponseDto getMenuItemById(Long id);
    public List<menuItemResponseDto> getMenuItemByRestaurantID(Long RestaurantId);
    public menuItemResponseDto createMenuItem(Long userId,String role,menuItemRequestDto dto);
    public menuItemResponseDto updateMenuItem(Long userId,String role,Long id , menuItemRequestDto dto);
    public String delete(Long menuItemId,Long id,String role);
}
