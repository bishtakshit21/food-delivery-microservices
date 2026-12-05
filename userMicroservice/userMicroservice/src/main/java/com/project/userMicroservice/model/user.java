package com.project.userMicroservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class user {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;
     @NotBlank
     private String username;
     @NotBlank
     private String password;
     @Email
     @Column(unique = true,nullable = false)
     private String email;
    @Enumerated(EnumType.STRING)
     private role role;

    public user(String username, String password, String email, role role) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.role = role;
    }
}
