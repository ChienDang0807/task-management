package com.chiendt.taskmanager.validator;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.chiendt.taskmanager.constant.TaskStatus;
import com.chiendt.taskmanager.dto.TaskCreateInput;
import com.chiendt.taskmanager.dto.request.CreateTaskRequest;
import com.chiendt.taskmanager.exception.ApiException;
import com.chiendt.taskmanager.repository.UserRepository;

@Component
public class TaskValidator {

    private final UserRepository userRepository;

    public TaskValidator(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public TaskCreateInput validateForCreate(CreateTaskRequest request) {
        if (request == null || !StringUtils.hasText(request.getTitle())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Tiêu đề không được trống");
        }
        if (!StringUtils.hasText(request.getAssigneeId())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Mã người được giao không được trống");
        }
        if (request.getDueDate() == null) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Ngày hết hạn (dueDate) không được trống");
        }
        UUID assigneeUuid;
        try {
            assigneeUuid = UUID.fromString(request.getAssigneeId().trim());
        } catch (IllegalArgumentException ex) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "assigneeId phải là mã người dùng hợp lệ");
        }
        if (!userRepository.existsById(assigneeUuid)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Người được giao không tồn tại");
        }
        LocalDate today = LocalDate.now();
        if (request.getDueDate().isBefore(today)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Ngày hết hạn không được trước ngày hiện tại");
        }
        String title = request.getTitle().trim();
        String description = request.getDescription() != null ? request.getDescription() : "";
        return new TaskCreateInput(title, description, assigneeUuid, request.getDueDate());
    }

    public void validateTaskId(String id) {
        if (!StringUtils.hasText(id)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Mã công việc là bắt buộc");
        }
    }

    public TaskStatus parseRequiredStatus(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Trạng thái là bắt buộc");
        }
        return parseStatusValue(raw.trim());
    }

    public TaskStatus parseOptionalStatus(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        return parseStatusValue(raw.trim());
    }

    public void validateStatusTransition(TaskStatus current, TaskStatus newStatus) {
        if (current == newStatus) {
            return;
        }
        if (current == TaskStatus.DONE) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Không thể đổi trạng thái công việc đã hoàn thành (DONE)");
        }
        if (current == TaskStatus.TODO && newStatus != TaskStatus.IN_PROGRESS) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Chuyển trạng thái không hợp lệ: từ TODO chỉ được chuyển sang IN_PROGRESS");
        }
        if (current == TaskStatus.IN_PROGRESS && newStatus != TaskStatus.DONE) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Chuyển trạng thái không hợp lệ: từ IN_PROGRESS chỉ được chuyển sang DONE");
        }
    }

    private static TaskStatus parseStatusValue(String raw) {
        try {
            return TaskStatus.valueOf(raw.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new ApiException(HttpStatus.BAD_REQUEST,
                    "Trạng thái phải là một trong: TODO, IN_PROGRESS, DONE");
        }
    }
}
