package com.chiendt.taskmanager.service.impl;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.chiendt.taskmanager.constant.Constants;
import com.chiendt.taskmanager.dto.UserCreateInput;
import com.chiendt.taskmanager.dto.request.CreateUserRequest;
import com.chiendt.taskmanager.dto.request.GetAllUsersRequest;
import com.chiendt.taskmanager.dto.response.UserResponse;
import com.chiendt.taskmanager.entity.User;
import com.chiendt.taskmanager.mapper.UserMapper;
import com.chiendt.taskmanager.repository.UserRepository;
import com.chiendt.taskmanager.service.UserService;
import com.chiendt.taskmanager.validator.UserValidator;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserValidator userValidator;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserValidator userValidator, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userValidator = userValidator;
        this.userMapper = userMapper;
    }

    @Override
    @Transactional
    public UserResponse create(CreateUserRequest request) {
        userValidator.validateForCreate(request);
        User user = userMapper.toEntity(request);
        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserResponse> getAll(GetAllUsersRequest filter) {
        Pageable pageable = PageRequest.of(
                filter.getPage(),
                filter.getSize(),
                Sort.by(Sort.Direction.ASC, Constants.UserField.NAME));
        if (StringUtils.hasText(filter.getName())) {
            return userRepository
                    .findByNameContainingIgnoreCase(filter.getName().trim(), pageable)
                    .map(userMapper::toResponse);
        }
        return userRepository.findAll(pageable).map(userMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(UUID id) {
        return userRepository.existsById(id);
    }
}
