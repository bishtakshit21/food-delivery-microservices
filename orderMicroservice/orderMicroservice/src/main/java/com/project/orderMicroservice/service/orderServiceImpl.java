package com.project.orderMicroservice.service;

import com.project.orderMicroservice.client.restaurantClient;
import com.project.orderMicroservice.dto.*;
import com.project.orderMicroservice.model.order;
import com.project.orderMicroservice.model.orderItem;
import com.project.orderMicroservice.model.orderStatus;
import com.project.orderMicroservice.repository.orderItemRepo;
import com.project.orderMicroservice.repository.orderRepo;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
@Service
@Transactional
public class orderServiceImpl implements orderService {
    private orderRepo orderRepo;
    private orderItemRepo orderItemRepo;
    private orderCacheHelper orderCacheHelper;
    private restaurantClient restaurantClient;
    public orderServiceImpl (orderRepo orderRepo,orderItemRepo orderItemRepo,orderCacheHelper orderCacheHelper,restaurantClient restaurantClient){
        this.orderRepo=orderRepo;
        this.orderItemRepo=orderItemRepo;
        this.restaurantClient=restaurantClient;
        this.orderCacheHelper=orderCacheHelper;
    }
    @Override
    @Cacheable(value = "orders")
    public List<orderResponseDto> getAll(String role) {
        if(!"ADMIN".equalsIgnoreCase(role)){
            throw  new RuntimeException("only admin can view all the orders");

        }
        return orderRepo.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    public orderResponseDto getOrderById(Long id,Long userId, String role) {
        orderResponseDto order=orderCacheHelper.getOrderById(id);
        restaurantResponseDto responseDto=restaurantClient.getById(order.getRestaurantId());

        boolean isOwner=responseDto.getOwnerId()!=null&&responseDto.getOwnerId().equals(userId);
        boolean isAdmin="ADMIN".equalsIgnoreCase(role);
        boolean isCustomer=order.getUserId()!=null && order.getUserId().equals(userId);
        if (!isAdmin && !isOwner && !isCustomer){
            throw  new RuntimeException("you can only delete your own order");
        }
        return order;
    }

    @Override
    public List<orderResponseDto> getOrderByUserId(Long id,Long userId,String role) {
       List< orderResponseDto> order=orderCacheHelper.getOrderByUserId(id);
        boolean isAdmin="ADMIN".equalsIgnoreCase(role);
        boolean isCustomer=id.equals(userId);
        if (!isAdmin && !isCustomer){
            throw  new RuntimeException("you can only delete your own order");
        }
        return order;
    }

    @Override
    @Caching(
            evict = {@CacheEvict(value = "orders",allEntries = true),
                    @CacheEvict(value = "orderr",allEntries = true)},
            put = {@CachePut(value ="order" ,key = "#result.id")}
    )
    public orderResponseDto placeOrder(orderRequestDto dto,Long userId,String role) {
        double totalAmount = 0.0;
        List<orderItem> itemsToSave = new ArrayList<>();

        for (orderItemRequestDto reqItem : dto.getOrderItems()) {
            menuItemResponseDto dish = restaurantClient.getMenuItemById(reqItem.getMenuItemId());

            if (!Boolean.TRUE.equals(dish.getIsAvailable())) {
                throw new RuntimeException("Dish is currently unavailable: " + dish.getName());
            }
            if (!dish.getRestaurant_Id().equals(dto.getRestaurantId())) {
                throw new RuntimeException("Dish " + dish.getName() + " does not belong to restaurant " + dto.getRestaurantId());
            }

            double itemTotal = dish.getPrice() * reqItem.getQuantity();
            totalAmount += itemTotal;

            orderItem item = new orderItem();
            item.setMenuItemId(dish.getId());
            item.setMenuItemName(dish.getName());
            item.setQuantity(reqItem.getQuantity());
            item.setPrice(dish.getPrice());
            itemsToSave.add(item);
        }

        order newOrder = new order(totalAmount, userId, dto.getRestaurantId(), LocalDate.now(), orderStatus.PLACED);

        order savedOrder = orderRepo.save(newOrder);

        for (orderItem item : itemsToSave) {
            item.setOrder(savedOrder);
        }

        List<orderItem> savedItems = orderItemRepo.saveAll(itemsToSave);

        return mapToResponse(savedOrder);
    }

    @Override
    @Caching(
            evict = {@CacheEvict(value = "orders",allEntries = true),
                    @CacheEvict(value = "orderr",allEntries = true)},
            put = {@CachePut(value ="order" ,key = "#id")}
    )
    public orderResponseDto updateOrder(Long  id,orderRequestDto dto,Long userId,String role) {
        order newOrder = orderRepo.findById(id).orElseThrow(()->new RuntimeException("the order you requested does not exist"));
        restaurantResponseDto responseDto=restaurantClient.getById(newOrder.getRestaurantId());
        boolean isOwner=responseDto.getOwnerId()!=null&&responseDto.getOwnerId().equals(userId);
        boolean isAdmin="ADMIN".equalsIgnoreCase(role);
        boolean isCustomer=newOrder.getUserId()!=null && newOrder.getUserId().equals(userId);
        if (!isAdmin && !isOwner && !isCustomer){
            throw  new RuntimeException("you can only delete your own order");
        }
        orderItemRepo.deleteAll(orderItemRepo.findByOrderId(id));

        double totalAmount = 0.0;
        List<orderItem> itemsToSave = new ArrayList<>();

        for (orderItemRequestDto reqItem : dto.getOrderItems()) {
            menuItemResponseDto dish = restaurantClient.getMenuItemById(reqItem.getMenuItemId());

            if (!Boolean.TRUE.equals(dish.getIsAvailable())) {
                throw new RuntimeException("Dish is currently unavailable: " + dish.getName());
            }
            if (!dish.getRestaurant_Id().equals(dto.getRestaurantId())) {
                throw new RuntimeException("Dish " + dish.getName() + " does not belong to restaurant " + dto.getRestaurantId());
            }

            double itemTotal = dish.getPrice() * reqItem.getQuantity();
            totalAmount += itemTotal;

            orderItem item = new orderItem();
            item.setMenuItemId(dish.getId());
            item.setMenuItemName(dish.getName());
            item.setQuantity(reqItem.getQuantity());
            item.setPrice(dish.getPrice());
            itemsToSave.add(item);
        }

        newOrder.setTotalAmount(totalAmount);
        newOrder.setRestaurantId(dto.getRestaurantId());
        newOrder.setCreatedAt(LocalDate.now());
        order savedOrder = orderRepo.save(newOrder);

        for (orderItem item : itemsToSave) {
            item.setOrder(savedOrder);
        }

        List<orderItem> savedItems = orderItemRepo.saveAll(itemsToSave);

        return mapToResponse(savedOrder);    }

    @Override
    @Caching(
            evict = {@CacheEvict(value = "orders",allEntries = true),
                    @CacheEvict(value = "orderr",allEntries = true)},
            put = {@CachePut(value ="order" ,key = "#id")}
    )
    public orderResponseDto updateOrderStatus(Long id, Long userId, String role, orderStatus status) {
        order order=orderRepo.findById(id).orElseThrow(()-> new RuntimeException("the order with provided id does not exist"));
        boolean isAdmin="ADMIN".equalsIgnoreCase(role);
        boolean isDeliveryAgent="DELIVERY_AGENT".equalsIgnoreCase(role);
        if(!isAdmin && !isDeliveryAgent){
            restaurantResponseDto responseDto=restaurantClient.getById(order.getRestaurantId());
            boolean isOwner=responseDto.getOwnerId()!=null && responseDto.getOwnerId().equals(userId);
            if (!isOwner){
                throw new RuntimeException("to change the delivery agent you need to be either owner or admin or delivery agent");
            }
        }
        order.setStatus(status);
        return mapToResponse(orderRepo.save(order));
    }

    @Override
    @Caching(evict = {@CacheEvict(value = "orders",allEntries = true),
            @CacheEvict(value = "orderr",allEntries = true),
            @CacheEvict(value = "order",key = "#id")})
    public String deleteOrder(Long id,Long userId,String role) {
        order order= orderRepo.findById(id).orElseThrow(()->new RuntimeException("the order you requested to delete does not exist"));
        restaurantResponseDto responseDto=restaurantClient.getById(order.getRestaurantId());
        boolean isOwner=responseDto.getOwnerId()!=null&&responseDto.getOwnerId().equals(userId);
        boolean isAdmin="ADMIN".equalsIgnoreCase(role);
        boolean isCustomer=order.getUserId()!=null && order.getUserId().equals(userId);
        if (!isAdmin && !isOwner && !isCustomer){
            throw  new RuntimeException("you can only delete your own order");
        }
        orderItemRepo.deleteAll(orderItemRepo.findByOrderId(id));
        orderRepo.deleteById(id);
        return "deleted successfully";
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
