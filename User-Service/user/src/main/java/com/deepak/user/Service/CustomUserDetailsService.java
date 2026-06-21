package com.deepak.user.Service;

import java.util.ArrayList;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.deepak.user.Exceptions.UserNotFoundException;
import com.deepak.user.Repository.UserRepository;
import com.deepak.user.model.UserEntity;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@Component
public class CustomUserDetailsService implements UserDetailsService{
   private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity userEntity=userRepository.findByUserId(username);
        if (userEntity==null) {
        throw new UserNotFoundException("USER Not FOUND WITH THIS ID "+ username);
        }
        return User.builder()
            .username(userEntity.getUserId()) 
            .password(userEntity.getPassword())
            .authorities(new ArrayList<>())
            .build();
    }

}
