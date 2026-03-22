package com.chiendt.taskmanager.mapper;

import com.chiendt.taskmanager.dto.request.CreateUserRequest;
import org.springframework.stereotype.Component;

import com.chiendt.taskmanager.dto.response.UserResponse;
import com.chiendt.taskmanager.entity.User;

@Component
public class UserMapper {

    public User toEntity(CreateUserRequest input) {
        User user = new User();
        user.setName(input.getName());
        user.setEmail(input.getEmail());
        return user;
    }

    public UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        return response;
    }
}
