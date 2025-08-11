package com.practice.ecommerce.service;

import com.practice.ecommerce.entity.User;
import com.practice.ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Scanner;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public User addUser(User user){
       return userRepository.save(user);
    }
}