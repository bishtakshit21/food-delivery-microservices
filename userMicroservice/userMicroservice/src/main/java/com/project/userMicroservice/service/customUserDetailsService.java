package com.project.userMicroservice.service;

import com.project.userMicroservice.model.user;
import com.project.userMicroservice.repository.userRepo;
import com.project.userMicroservice.security.customUserDetails;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class customUserDetailsService implements UserDetailsService {
    private userRepo userRepo;
    public customUserDetailsService(userRepo userRepo){
        this.userRepo=userRepo;
    }
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        user user=userRepo.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("this under does not exist"));
        customUserDetails userDetails=new customUserDetails(user);
        return userDetails;
    }
}
