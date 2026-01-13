package com.app.service;

import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.app.dto.UserRegistrationDto;
import com.app.model.Role;
import com.app.model.User;
import com.app.repo.UserRepository;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {

	private PasswordEncoder passwordEncoder;
	private UserRepository userRepository;

    @Autowired
    public UserServiceImpl(PasswordEncoder passwordEncoder, UserRepository userRepository) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    @Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
        User user=userRepository.findByUsernameOrEmail(username,username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with this username or email"));

            //System.out.println(user.getUsername()+" + "+user.getPassword());


        return new org.springframework.security.core.userdetails.User(
                 user.getUsername(),
				  user.getPassword(), 
				  mapRolesToAuthorities(user.getRoles())); 
				      
	}

	private Collection<? extends GrantedAuthority> mapRolesToAuthorities(Collection<Role> roles) {
		// TODO Auto-generated method stub
		return roles.stream().map(role -> new 
				SimpleGrantedAuthority(role.getName())).collect(Collectors.toList());
	}

	@Override
	public User save(UserRegistrationDto registrationDto) {
		// TODO Auto-generated method stub
		User user=new User(
                registrationDto.getName(),
                registrationDto.getUsername()
				,registrationDto.getEmail(),
                passwordEncoder.encode(registrationDto.getPassword()),
                Set.of(new Role("ROLE_USER"))
        );
		return userRepository.save(user);
	}

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String Username) {
        return userRepository.existsByUsername(Username);
    }

}
