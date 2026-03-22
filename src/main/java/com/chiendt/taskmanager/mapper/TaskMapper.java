package com.chiendt.taskmanager.mapper;

import org.springframework.stereotype.Component;

import com.chiendt.taskmanager.constant.TaskStatus;
import com.chiendt.taskmanager.dto.TaskCreateInput;
import com.chiendt.taskmanager.dto.response.TaskResponse;
import com.chiendt.taskmanager.entity.Task;

@Component
public class TaskMapper {

    public Task toNewEntity(TaskCreateInput input) {
        Task task = new Task();
        task.setTitle(input.getTitle());
        task.setDescription(input.getDescription());
        task.setAssigneeId(input.getAssigneeId().toString());
        task.setDueDate(input.getDueDate());
        task.setStatus(TaskStatus.TODO);
        return task;
    }

    public TaskResponse toResponse(Task task) {
        TaskResponse response = new TaskResponse();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setAssigneeId(task.getAssigneeId());
        response.setDueDate(task.getDueDate());
        response.setStatus(task.getStatus());
        return response;
    }
}
