package com.project.restaurantMicroservice.repository;

import com.project.restaurantMicroservice.entity.menuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface menuItemRepo extends JpaRepository<menuItem,Long> {
    List<menuItem> findByRestaurantId(Long id);
}
