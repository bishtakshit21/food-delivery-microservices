package com.project.restaurantMicroservice.service;

import com.project.restaurantMicroservice.dtos.menuItemRequestDto;
import com.project.restaurantMicroservice.dtos.menuItemResponseDto;
import com.project.restaurantMicroservice.entity.menuItem;
import com.project.restaurantMicroservice.repository.menuItemRepo;
import com.project.restaurantMicroservice.repository.restaurantRepo;
import org.hibernate.grammars.hql.HqlParser;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class menuItemServiceImpl implements menuItemService{
    private menuItemRepo menuItemRepo;
    private restaurantRepo restaurantRepo;
    public menuItemServiceImpl(menuItemRepo menuItemRepo, restaurantRepo restaurantRepo){
        this.menuItemRepo=menuItemRepo;
        this.restaurantRepo=restaurantRepo;
    }
    @Override
    @Cacheable(value = "menuItems")
    public List<menuItemResponseDto> getAll() {
        return menuItemRepo.findAll().stream().map(this::mapToResponse).toList();
    }

    @Override
    @Cacheable(value = "menuItem",key="#id")
    public menuItemResponseDto getMenuItemById(Long id) {
        return mapToResponse(menuItemRepo.findById(id).orElseThrow(()-> new RuntimeException("the menu item does not exist with provided id")));
    }

    @Override
    @Cacheable(value = "menuItemss", key="#RestaurantId")
    public List<menuItemResponseDto> getMenuItemByRestaurantID(Long RestaurantId) {
        return menuItemRepo.findByRestaurantId(RestaurantId).stream().map(this::mapToResponse).toList();
    }

    @Override
    @Caching(put = {@CachePut(value = "menuItem" , key = "#result.id")},
            evict = {@CacheEvict(value = "menuItems", allEntries = true),
                    @CacheEvict(value = "menuItemss", allEntries = true)
})
    public menuItemResponseDto createMenuItem(Long userId,String role,menuItemRequestDto dto) {

        menuItem menuItem=new menuItem();
        menuItem.setName(dto.getName());
        menuItem.setDescription(dto.getDescription());
        menuItem.setIsAvailable(dto.getIsAvailable());
        menuItem.setPrice(dto.getPrice());
        menuItem.setRestaurant(restaurantRepo.findById(dto.getRestaurant_Id()).orElseThrow(()->new RuntimeException("restaurant does not exist with given id")));

        Long ownerId=menuItem.getRestaurant().getOwnerId();
        boolean isOwner =ownerId!=null&&ownerId.equals(userId);
        boolean isAdmin="ADMIN".equalsIgnoreCase(role);
        if (!isAdmin && !isOwner){
            throw new RuntimeException("you can create items for your own restaurant only");
        }
        menuItem menuItem1=menuItemRepo.save(menuItem);
        return mapToResponse(menuItem1);
    }

    @Override
    @Caching(put = {@CachePut(value = "menuItem" , key = "#menuItemId")},
            evict = {@CacheEvict(value = "menuItems", allEntries = true),
                    @CacheEvict(value = "menuItemss", key = "#result.restaurant_Id")
            })
    public menuItemResponseDto updateMenuItem(Long userId,String role,Long menuItemId, menuItemRequestDto dto) {
        menuItem menuItem=menuItemRepo.findById(menuItemId).orElseThrow(()-> new RuntimeException("menuitem does not exist with the given id") );
        Long ownerId=menuItem.getRestaurant().getOwnerId();
        boolean isOwner =ownerId!=null&&ownerId.equals(userId);
        boolean isAdmin="ADMIN".equalsIgnoreCase(role);
        if (!isAdmin && !isOwner){
            throw new RuntimeException("you can update items for your own restaurant only");
        }
        menuItem.setName(dto.getName());
        menuItem.setDescription(dto.getDescription());
        menuItem.setIsAvailable(dto.getIsAvailable());
        menuItem.setPrice(dto.getPrice());
        menuItem menuItem1=menuItemRepo.save(menuItem);
        return mapToResponse(menuItem1);
    }

    @Override
    @Caching(evict= {@CacheEvict(value = "menuItem" , key="#menuItemId" ),
            @CacheEvict(value = "menuItems", allEntries = true),
            @CacheEvict(value = "menuItemss", allEntries = true)
            })
    public String delete(Long menuItemId,Long id,String role) {
        menuItem item=menuItemRepo.findById(menuItemId).orElseThrow(()->new RuntimeException("the menu item does not exist"));
        Long ownerId=item.getRestaurant().getOwnerId();
        boolean isOwner =ownerId!=null&&ownerId.equals(id);
        boolean isAdmin="ADMIN".equalsIgnoreCase(role);
        if (!isAdmin && !isOwner){
            throw new RuntimeException("you can delete items from your own restaurant only");
        }
        menuItemRepo.deleteById(menuItemId);
        return "deleted successfully";
    }

    public menuItemResponseDto mapToResponse(menuItem menuItem){
        menuItemResponseDto dto=new menuItemResponseDto();
        dto.setId(menuItem.getId());
        dto.setName(menuItem.getName());
        dto.setPrice(menuItem.getPrice());
        dto.setDescription(menuItem.getDescription());
        dto.setIsAvailable(menuItem.getIsAvailable());
        dto.setRestaurant_Id(menuItem.getRestaurant().getId());
        return dto;
    }
}
