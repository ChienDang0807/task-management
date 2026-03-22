package com.chiendt.taskmanager.controller;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.chiendt.taskmanager.dto.request.CreateTaskRequest;
import com.chiendt.taskmanager.dto.response.TaskResponse;
import com.chiendt.taskmanager.dto.request.UpdateTaskStatusRequest;
import com.chiendt.taskmanager.dto.request.GetAllTasksRequest;
import com.chiendt.taskmanager.service.TaskService;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse create(@RequestBody CreateTaskRequest request) {
        return taskService.create(request);
    }

    @PatchMapping("/{id}/status")
    public TaskResponse updateStatus(
            @PathVariable String id,
            @RequestBody UpdateTaskStatusRequest body) {
        return taskService.updateStatus(id, body != null ? body.getStatus() : null);
    }

    @GetMapping
    public Page<TaskResponse> list(
            @RequestParam(required = false) String assigneeId,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) LocalDate dueDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return taskService.getAll(new GetAllTasksRequest(assigneeId, status, dueDate, page, size));
    }

    @GetMapping("/{id}")
    public TaskResponse getById(@PathVariable String id) {
        return taskService.getById(id);
    }
}
