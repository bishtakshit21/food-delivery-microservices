package com.project.restaurantMicroservice.controller;

import com.project.restaurantMicroservice.dtos.restaurantRequestDto;
import com.project.restaurantMicroservice.dtos.restaurantResponseDto;
import com.project.restaurantMicroservice.security.requiredRole;
import com.project.restaurantMicroservice.service.restaurantService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurant")
public class restaurantController {
   private restaurantService restaurantService;
   public restaurantController(restaurantService restaurantService){
       this.restaurantService=restaurantService;
   }

    @GetMapping

    public ResponseEntity<List<restaurantResponseDto>> getAll(){
        return ResponseEntity.ok(restaurantService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<restaurantResponseDto> getById(@PathVariable Long id){
        return ResponseEntity.ok(restaurantService.getRestaurantById(id));
    }

    @PostMapping
    @requiredRole({"ADMIN"})
    public ResponseEntity<restaurantResponseDto> createRestaurant(
            @RequestHeader(value = "x-User-Role") String role,
            @Valid @RequestBody restaurantRequestDto dto){
       return ResponseEntity.status(HttpStatus.CREATED).body(restaurantService.createRestaurant(role,dto));
    }

    @PutMapping("/{id}")
    @requiredRole({"ADMIN" , "OWNER"})
    public ResponseEntity<restaurantResponseDto> updateRestaurant(
            @RequestHeader(value = "x-User-Id") Long userId,
            @RequestHeader(value = "x-User-Role") String role,
            @PathVariable Long id,
            @Valid @RequestBody restaurantRequestDto dto){
        return ResponseEntity.ok(restaurantService.updateRestaurant(userId,role,id,dto));
    }

    @DeleteMapping("/delete/{restaurantId}")
    @requiredRole({"ADMIN" , "OWNER"})
    public ResponseEntity<String> deleteRestaurant(
            @RequestHeader(value = "x-User-Id") Long userId,
            @RequestHeader(value = "x-User-Role") String role,
            @PathVariable Long restaurantId){
        return ResponseEntity.ok(restaurantService.deleteRestaurant(userId,role,restaurantId));

    }

}
