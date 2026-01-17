package com.project.ownproject.controller.reuest;

import lombok.Data;

@Data
public class UserRequest {
    private Integer id;
    private String userName;
    private String firstName;
    private String lastName;
    private String email;
    private String password;

}
