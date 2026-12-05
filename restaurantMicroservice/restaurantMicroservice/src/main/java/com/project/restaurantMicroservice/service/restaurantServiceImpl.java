package com.project.restaurantMicroservice.service;

import com.project.restaurantMicroservice.dtos.restaurantRequestDto;
import com.project.restaurantMicroservice.dtos.restaurantResponseDto;
import com.project.restaurantMicroservice.entity.restaurant;
import com.project.restaurantMicroservice.repository.restaurantRepo;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class restaurantServiceImpl implements restaurantService{
   private final restaurantRepo restaurantRepo;
   public restaurantServiceImpl(restaurantRepo restaurantRepo){
       this.restaurantRepo=restaurantRepo;

   }
    @Override
    @Cacheable(value = "restaurants")
    public List<restaurantResponseDto> getAll() {
       return restaurantRepo.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    @Cacheable(value = "restaurant",key = "#id")
    public restaurantResponseDto getRestaurantById(Long id) {
        return mapToResponse(restaurantRepo.findById(id).orElseThrow(()->new RuntimeException("the provided does not exist ")));
    }

    @Override
    @Caching(
            put = {@CachePut(value = "restaurant",key="#result.id")},
            evict ={@CacheEvict(value = "restaurants" ,allEntries = true)}
    )
    public restaurantResponseDto createRestaurant(String role,restaurantRequestDto dto) {
        restaurant Restaurant=new restaurant();
        boolean isAdmin="ADMIN".equalsIgnoreCase(role);
        if (!isAdmin){
            throw new RuntimeException("only admin can create restaurant");
        }
        Restaurant.setAddress(dto.getAddress());
        Restaurant.setContactNumber(dto.getContactNumber());
        Restaurant.setIsOpen(dto.getIsOpen());
        Restaurant.setName(dto.getName());
        Restaurant.setOwnerId(dto.getOwnerId());
        restaurant restaurant=restaurantRepo.save(Restaurant);
        return mapToResponse(restaurant);
    }

    @Override
    @Caching(
            put = {@CachePut(value = "restaurant",key="#id")},
            evict ={@CacheEvict(value = "restaurants", allEntries = true)}
    )
    public restaurantResponseDto updateRestaurant(Long userId,String role,Long id, restaurantRequestDto dto) {
        restaurant Restaurant=restaurantRepo.findById(id).orElseThrow(()-> new RuntimeException("the requested id does not exist"));
        boolean isOwner=Restaurant.getOwnerId().equals(userId);
        boolean isAdmin="ADMIN".equalsIgnoreCase(role);
        if (!isAdmin&&!isOwner){
            throw new RuntimeException("you can only update your own restaurant");
        }
        Restaurant.setAddress(dto.getAddress());
        Restaurant.setContactNumber(dto.getContactNumber());
        Restaurant.setIsOpen(dto.getIsOpen());
        Restaurant.setName(dto.getName());
        restaurant restaurant=restaurantRepo.save(Restaurant);
        return mapToResponse(restaurant);
    }

    @Override
    @Caching(
        evict ={@CacheEvict(value = "restaurant", key="#id"),
        @CacheEvict(value = "restaurants", allEntries = true)}
    )
    public String deleteRestaurant(Long userId,String role,Long id) {
       restaurant restaurant1=restaurantRepo.findById(id).orElseThrow(()->new RuntimeException("you can only update your own restaurant"));
        boolean isOwner=restaurant1.getOwnerId().equals(userId);
        boolean isAdmin="ADMIN".equalsIgnoreCase(role);
        if (!isAdmin&&!isOwner){
            throw new RuntimeException("you can only delete your own restaurant");
        }
        restaurantRepo.deleteById(id);
        return "deleted successfully";
    }

    public restaurantResponseDto mapToResponse(restaurant restaurant){
       restaurantResponseDto dto=new restaurantResponseDto();
       dto.setAddress(restaurant.getAddress());
       dto.setContactNumber(restaurant.getContactNumber());
       dto.setId(restaurant.getId());
       dto.setOwnerId(restaurant.getOwnerId());
       dto.setIsOpen(restaurant.getIsOpen());
       dto.setName(restaurant.getName());
       return dto;
    }
}
