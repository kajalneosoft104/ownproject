package com.project.ownproject.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.ownproject.controller.response.UserResponse;
import com.project.ownproject.controller.reuest.UserRequest;
import com.project.ownproject.domain.User;
import com.project.ownproject.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ObjectMapper objectMapper;

    public UserService(UserRepository userRepository,ObjectMapper objectMapper){
        this.userRepository=userRepository;
        this.objectMapper=objectMapper;
    }

    public UserResponse createUpdateUser(UserRequest userRequest){
        User user = objectMapper.convertValue(userRequest, User.class);
        if (user.getId() == null){
            user =  userRepository.save(user);
        }
        else {
           User existingUser =  userRepository.findById(user.getId()).get();
            existingUser.setUserName(user.getUserName());
            existingUser.setFirstName(user.getFirstName());
            existingUser.setLastName(user.getLastName());
            existingUser.setPassword(user.getPassword());
            existingUser.setEmail(user.getEmail());
            user = userRepository.save(existingUser);
        }
        return objectMapper.convertValue(user,UserResponse.class);
    }


    public UserResponse getUser(Integer id) {
        User existingUser = userRepository.findById(id).get();
        return objectMapper.convertValue(existingUser,UserResponse.class);
    }


    public String deleteUser(Integer id) {
       User existinguser = userRepository.findById(id).get();
       existinguser.setIsActive(Boolean.TRUE);
       userRepository.save(existinguser);
       return "user id :"+existinguser.getId();
    }
}
