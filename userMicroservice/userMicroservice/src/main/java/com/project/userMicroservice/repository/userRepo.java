package com.project.userMicroservice.repository;

import com.project.userMicroservice.model.user;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface userRepo extends JpaRepository<user, Long> {
    Optional<user> findByEmail(String email);
}
