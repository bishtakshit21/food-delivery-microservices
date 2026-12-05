package com.project.restaurantMicroservice.repository;

import com.project.restaurantMicroservice.entity.menuItem;
import com.project.restaurantMicroservice.entity.restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface restaurantRepo extends JpaRepository<restaurant,Long> {
restaurant findByOwnerId(Long ownerId);
}
