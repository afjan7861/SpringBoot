package com.app.service;


import org.springframework.security.core.userdetails.UserDetailsService;

import com.app.dto.UserRegistrationDto;
import com.app.model.User;

public interface UserService extends UserDetailsService{
	
	User save(UserRegistrationDto registrationDto);

    boolean existsByEmail(String email);

    boolean existsByUsername(String Username);

}
