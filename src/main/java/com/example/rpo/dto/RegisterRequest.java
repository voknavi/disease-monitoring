package com.example.rpo.dto;
import lombok.Data;

@Data
public class RegisterRequest {
    private String username;
    private String password;
    private Integer roleId;
}
