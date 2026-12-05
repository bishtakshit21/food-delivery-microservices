package com.project.userMicroservice.controller;

import com.project.userMicroservice.dto.authResponseDto;
import com.project.userMicroservice.dto.loginRequestDto;
import com.project.userMicroservice.dto.registerRequestDto;
import com.project.userMicroservice.service.authService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class authController {

    private authService authService;
    public authController(authService authService){
        this.authService=authService;
    }
    @PostMapping("/register")
    public ResponseEntity<authResponseDto> register(@Valid @RequestBody registerRequestDto dto) {
        return new ResponseEntity<>(authService.register(dto), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<authResponseDto> login(@Valid @RequestBody loginRequestDto dto) {
        return ResponseEntity.ok(authService.login(dto));
    }
}
