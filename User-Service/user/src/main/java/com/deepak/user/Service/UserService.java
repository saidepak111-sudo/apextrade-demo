package com.deepak.user.Service;

import com.deepak.user.dto.LoginDtO;
import com.deepak.user.dto.UserDto;

public interface UserService {
 String saveUser(UserDto user);
 String deleteUser(String userId);
 String updateUser(String userId,UserDto user);
 String login (LoginDtO loginDtO);
} 
