package com.chiendt.taskmanager.service;

import java.util.UUID;

import org.springframework.data.domain.Page;

import com.chiendt.taskmanager.dto.request.CreateUserRequest;
import com.chiendt.taskmanager.dto.request.GetAllUsersRequest;
import com.chiendt.taskmanager.dto.response.UserResponse;

public interface UserService {

    UserResponse create(CreateUserRequest request);

    Page<UserResponse> getAll(GetAllUsersRequest filter);

    boolean existsById(UUID id);
}
