package com.project.restaurantMicroservice.controller;

import com.project.restaurantMicroservice.dtos.menuItemRequestDto;
import com.project.restaurantMicroservice.dtos.menuItemResponseDto;
import com.project.restaurantMicroservice.security.requiredRole;
import com.project.restaurantMicroservice.service.menuItemService;
import jakarta.validation.Valid;
import lombok.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/MenuItem")
public class menuItemController {
    private menuItemService menuItemService;
    public menuItemController (menuItemService menuItemService){
        this.menuItemService=menuItemService;
    }
    @GetMapping
    public ResponseEntity<List<menuItemResponseDto>> getAll(){
        return ResponseEntity.ok(menuItemService.getAll());
    }

    @GetMapping("/getMenuItemById/{id}")
    public ResponseEntity<menuItemResponseDto> getMenuItemById(@PathVariable Long id){
        return ResponseEntity.ok(menuItemService.getMenuItemById(id));

    }
    @GetMapping("/getMenuItemByRestaurantId/{id}")
    public ResponseEntity<List<menuItemResponseDto>> getMenuItemByRestaurantId(@PathVariable Long id){
        return ResponseEntity.ok(menuItemService.getMenuItemByRestaurantID(id));
    }

    @PostMapping
    @requiredRole({ "ADMIN" , "OWNER" })
    public ResponseEntity<menuItemResponseDto> createMenuItem(
            @RequestHeader(value = "X-User-Id") Long userId,
            @RequestHeader(value = "X-User-Role") String role,
            @Valid @RequestBody menuItemRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(menuItemService.createMenuItem(userId,role,dto));
    }

    @PutMapping("/{id}")
    @requiredRole({"ADMIN" , "OWNER"})

    public ResponseEntity<menuItemResponseDto> updateMenuItem(
            @RequestHeader(value = "X-User-Id") Long userId,
            @RequestHeader(value = "X-User-Role") String role,
            @Valid @RequestBody menuItemRequestDto dto ,
            @PathVariable Long id){
        return ResponseEntity.ok(menuItemService.updateMenuItem(userId,role,id,dto));
    }

    @DeleteMapping("/{menuItemId}")
    @requiredRole({"ADMIN" , "OWNER"})
    public ResponseEntity<String> deletemenuItem (
            @RequestHeader(value = "X-User-Id") Long id,
            @RequestHeader(value = "X-User-Role") String role,
            @PathVariable Long menuItemId){
        return ResponseEntity.ok(menuItemService.delete(menuItemId,id,role));
    }
}
