package com.fintrack.user.dto;


import com.fintrack.user.Role;
import com.fintrack.user.User;

public record UserResponse(Long id, String name, String email, Role role) {


    public static UserResponse from (User user){

        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole()
        );
    }
}
