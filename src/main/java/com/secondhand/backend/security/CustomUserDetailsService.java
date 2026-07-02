package com.secondhand.backend.security;


import com.secondhand.backend.entity.User;
import com.secondhand.backend.service.UserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserService userService;

    //constructor
    public CustomUserDetailsService(UserService userService){
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Optional<User> optionalUser = userService.findByUsername(username);
        if(optionalUser.isEmpty()){
            throw new UsernameNotFoundException("Invalid username");
        }

        User user = optionalUser.get();

        return new CustomUserDetails(user);
    }
}
