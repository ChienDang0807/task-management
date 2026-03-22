package com.chiendt.taskmanager.service;

import org.springframework.data.domain.Page;

import com.chiendt.taskmanager.dto.request.CreateTaskRequest;
import com.chiendt.taskmanager.dto.request.GetAllTasksRequest;
import com.chiendt.taskmanager.dto.response.TaskResponse;

public interface TaskService {

    TaskResponse create(CreateTaskRequest request);

    TaskResponse updateStatus(String id, String statusRaw);

    Page<TaskResponse> getAll(GetAllTasksRequest filter);

    TaskResponse getById(String id);
}
