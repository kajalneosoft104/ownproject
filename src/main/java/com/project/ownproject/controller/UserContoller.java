package com.project.ownproject.controller;

import com.project.ownproject.controller.response.ResponseEnvelope;
import com.project.ownproject.controller.response.UserResponse;
import com.project.ownproject.controller.reuest.UserRequest;
import com.project.ownproject.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserContoller {

    private final UserService userService;

    public UserContoller(UserService userService){
        this.userService=userService;
    }

    @PostMapping
    public ResponseEntity<ResponseEnvelope<UserResponse>> createUpdateUser(@RequestBody UserRequest userRequest){
        return ResponseEntity.ok(new ResponseEnvelope<>(HttpStatus.OK.value(),(userRequest.getId() == null ? "user created successfully" : "user updated successfully "),userService.createUpdateUser(userRequest)));
    }

    @GetMapping("/id")
    public ResponseEntity<ResponseEnvelope<UserResponse>> getUser(@RequestParam Integer id)
    {
        return ResponseEntity.ok(new ResponseEnvelope<>(HttpStatus.OK.value(), "User Created successfully",userService.getUser(id)));
    }

    @DeleteMapping("/id")
    public ResponseEntity<ResponseEnvelope<String>> deleteUser(@RequestParam Integer id){
        return ResponseEntity.ok(new ResponseEnvelope<>(HttpStatus.OK.value(),"user deleted successfully", userService.deleteUser(id)));
    }


}
