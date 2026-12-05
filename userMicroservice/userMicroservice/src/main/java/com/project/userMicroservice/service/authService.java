package com.project.userMicroservice.service;

import com.project.userMicroservice.dto.authResponseDto;
import com.project.userMicroservice.dto.loginRequestDto;
import com.project.userMicroservice.dto.registerRequestDto;
import com.project.userMicroservice.model.role;
import com.project.userMicroservice.model.user;
import com.project.userMicroservice.repository.userRepo;
import com.project.userMicroservice.security.customUserDetails;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class authService {
    private PasswordEncoder encoder;
    private JwtEncoder jwtEncoder;
    private userRepo userRepo;
    private AuthenticationManager manager;
    public authService (PasswordEncoder encoder,AuthenticationManager manager,userRepo userRepo,JwtEncoder jwtEncoder){
        this.encoder=encoder;
        this.jwtEncoder=jwtEncoder;
        this.userRepo=userRepo;
        this.manager=manager;
    }
private String generateToken(user u){
    Instant now =Instant.now();

    JwtClaimsSet claims= JwtClaimsSet.builder()
            .issuer("auth-service")
            .issuedAt(now)
            .expiresAt(now.plus(1, ChronoUnit.HOURS))
            .subject(u.getEmail())
            .claim("roles", u.getRole().name())
            .claim("userId",u.getId())
            .build();

    JwsHeader header =JwsHeader.with(MacAlgorithm.HS256).build();
    return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
}

public authResponseDto login(loginRequestDto dto){
        Authentication auth = manager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword())
        );

        customUserDetails userDetails = (customUserDetails) auth.getPrincipal();
        user existingUser = userDetails.getUser();
        String token = generateToken(existingUser);

        return new authResponseDto(
                existingUser.getId(),
                existingUser.getUsername(),
                existingUser.getEmail(),
                existingUser.getRole(),
                token
        );
}
public authResponseDto register(registerRequestDto dto){
        if(userRepo.findByEmail(dto.getEmail()).isPresent()){
            throw new RuntimeException("email already exists");
        }
        user newUser=new user();
        newUser.setUsername(dto.getUsername());
        newUser.setEmail(dto.getEmail());
        newUser.setPassword(encoder.encode(dto.getPassword()));
        newUser.setRole(role.CUSTOMER);
        user savedUser=userRepo.save(newUser);
        String token=generateToken(savedUser);
        return new authResponseDto(savedUser.getId(),savedUser.getUsername(),savedUser.getEmail(),savedUser.getRole(),token);
}
}
