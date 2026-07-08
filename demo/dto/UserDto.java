package com.example.demo.dto;

import lombok.Data;

@Data
public class UserDto {
    private long id;
    private String name;
    private String email;
    
    private UserDto2 userDto2;
   
}
