package com.project.orderMicroservice.controller;

import com.project.orderMicroservice.dto.orderRequestDto;
import com.project.orderMicroservice.dto.orderResponseDto;
import com.project.orderMicroservice.model.orderStatus;
import com.project.orderMicroservice.security.requiredRole;
import com.project.orderMicroservice.service.orderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/order")
public class orderController {
    private orderService orderService;
    public orderController(orderService orderService){
        this.orderService=orderService;
    }
    @GetMapping
    public List<orderResponseDto> getAll(@RequestHeader(value = "X-User-Role", required = false) String role){
    return orderService.getAll(role);
    };

    @GetMapping("/getOrderById/{id}")
    public orderResponseDto getOrderById(
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable Long id){
     return orderService.getOrderById(id,userId,role) ;
    }
    @GetMapping("/getOrderByUserId/{id}")
    public List<orderResponseDto> getOrderByUserId(
            @PathVariable Long id,
            @RequestHeader(value = "X-User-Role", required = false) String role,
            @RequestHeader("X-User-Id") Long userId){
        return orderService.getOrderByUserId(id,userId,role);
    }
    @PostMapping
    public orderResponseDto placeOrder(@RequestHeader("X-User-Id") Long userId,
                                       @RequestHeader(value = "X-User-Role", required = false) String role,
                                       @Valid @RequestBody orderRequestDto dto){
        return orderService.placeOrder(dto, userId,role);
    }
    @PutMapping("/commonUpdate/{id}")
    @requiredRole({"ADMIN","OWNER","CUSTOMER"})
    public  orderResponseDto updateOrder(@PathVariable Long id,
                                         @RequestHeader("X-User-Id") Long userId,
                                         @RequestHeader(value = "X-User-Role", required = false) String role,
                                         @Valid @RequestBody orderRequestDto dto){
        return orderService.updateOrder(id,dto,userId,role);
    }
    @PutMapping("changeStatus/{id}/{status}")
    @requiredRole({"ADMIN","OWNER","DELIVERY_AGENT"})
    public  orderResponseDto updateOrderStatus(@PathVariable Long id,
                                               @RequestHeader("X-User-Id") Long userId,
                                               @RequestHeader(value = "X-User-Role", required = false) String role,
                                               @PathVariable orderStatus status){
        return orderService.updateOrderStatus(id,userId,role,status);
    }
    @DeleteMapping("/deleteorder/{id}")
    @requiredRole({"ADMIN","OWNER","CUSTOMER"})
    public String deleteOrder(
            @PathVariable Long id,
            @RequestHeader("X-User-Id") Long userId,
            @RequestHeader("X-User-Role") String role
    ){
       return orderService.deleteOrder(id,userId,role);
    }
}

