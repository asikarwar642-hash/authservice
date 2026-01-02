package com.authservicejune.service;

import com.authservicejune.dto.APIResponse;
import com.authservicejune.dto.UserDto;
import com.authservicejune.entity.User;
import com.authservicejune.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

public APIResponse <String> register (UserDto dto){
    APIResponse <String> response = new APIResponse<>();
    if(userRepository.existsByUsername(dto.getUsername())){
        response.setMessage("error");
        response.setStatus(500);
        response.setData("username exists");
        return response;
    }
    if(userRepository.existsByEmail(dto.getEmail())){
        response.setMessage("error");
        response.setStatus(500);
        response.setData("email exists");
        return response;
    }
    User user = new User();
    BeanUtils.copyProperties(dto,user);
    user.setPassword(passwordEncoder.encode(dto.getPassword()));
    userRepository.save(user);

    response.setMessage("Done");
    response.setStatus(200);
    response.setData("User is created");
    return response;

    }

}
