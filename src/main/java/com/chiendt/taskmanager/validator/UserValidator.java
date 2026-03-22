package com.chiendt.taskmanager.validator;

import java.util.regex.Pattern;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.chiendt.taskmanager.dto.UserCreateInput;
import com.chiendt.taskmanager.dto.request.CreateUserRequest;
import com.chiendt.taskmanager.exception.ApiException;
import com.chiendt.taskmanager.repository.UserRepository;

@Component
public class UserValidator {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,}$");

    private final UserRepository userRepository;

    public UserValidator(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserCreateInput validateForCreate(CreateUserRequest request) {
        if (request == null || !StringUtils.hasText(request.getName())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Tên không được trống");
        }
        if (!StringUtils.hasText(request.getEmail())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Email không được trống");
        }
        String email = request.getEmail().trim();
        String name = request.getName().trim();
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Email không đúng định dạng");
        }
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new ApiException(HttpStatus.CONFLICT, "Email đã tồn tại");
        }
        return new UserCreateInput(name, email);
    }
}
