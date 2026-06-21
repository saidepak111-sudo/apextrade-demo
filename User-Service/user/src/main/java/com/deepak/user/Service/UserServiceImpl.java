package com.deepak.user.Service;


import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.deepak.user.Exceptions.UserNotFoundException;
import com.deepak.user.Repository.UserRepository;
import com.deepak.user.Security.JwtProvider;
import com.deepak.user.dto.LoginDtO;
import com.deepak.user.dto.UserDto;
import com.deepak.user.model.UserEntity;


import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtProvider jwtProvider;
    private final PasswordEncoder passwordEncoder;
@Override
    public String saveUser(UserDto user) {
       UserEntity newuser = new UserEntity();
       newuser.setDob(user.getDob());
       newuser.setEmail(user.getEmail());
       newuser.setName(user.getName());     
       
     
       newuser.setPassword(passwordEncoder.encode(user.getPassword()));
       newuser.setUserId(user.getUserId());
       
       userRepository.save(newuser);
       return "USER SAVED SUCCESSFULLY";
    }

    @Override
    public String deleteUser(String userId) {
        if (!userRepository.existsByUserId(userId)) {
          throw new UserNotFoundException("USER Not FOUND WITH THIS ID "+ userId);
        }
        userRepository.deleteByUserId(userId);
        return "USER DELETED SUCCESSFULLY";
    }

   @Override
    public String updateUser(String userId, UserDto user) {
        if (!userRepository.existsByUserId(userId)) {
          throw new UserNotFoundException("USER NOT FOUND WITH THIS ID " + userId);
        }
        
        
        UserEntity existingUser = userRepository.findByUserId(userId);
      
        existingUser.setDob(user.getDob());
        existingUser.setEmail(user.getEmail());
        existingUser.setName(user.getName());     
        
       
        if (user.getPassword() != null && !user.getPassword().trim().isEmpty()) {
            existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
        }
     
        userRepository.save(existingUser); 
        
        return "USER DETAILS UPDATED SUCCESSFULLY";
    }

    @Override
    public String login(LoginDtO loginDtO) {
       Authentication auth=authenticationManager.authenticate(
         new UsernamePasswordAuthenticationToken(loginDtO.getUserId(),loginDtO.getPassword()));
        return jwtProvider.generateToken(auth);
        

    }

}
