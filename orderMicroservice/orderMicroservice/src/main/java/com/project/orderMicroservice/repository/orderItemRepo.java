package com.project.orderMicroservice.repository;

import com.project.orderMicroservice.model.orderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface orderItemRepo extends JpaRepository<orderItem,Long> {
    List<orderItem> findByOrderId(Long id);
}
