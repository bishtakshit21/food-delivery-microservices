package com.project.orderMicroservice.repository;

import com.project.orderMicroservice.model.order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@Repository
public interface orderRepo extends JpaRepository<order, Long > {
    List<order> findByUserId(Long id);
}
