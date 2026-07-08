package com.example.demo.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import lombok.Data;

@Table("users")
@Data
public class User {
    @Id
    private Long id;
    private String name;
    private String email;
    // Getters & Setters
}

