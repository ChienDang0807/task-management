package com.chiendt.taskmanager.dto.response;

import java.time.LocalDate;

import com.chiendt.taskmanager.constant.TaskStatus;

public class TaskResponse {

    private String id;
    private String title;
    private String description;
    private String assigneeId;
    private LocalDate dueDate;
    private TaskStatus status;

    public TaskResponse() {
    }

    public TaskResponse(String id, String title, String description, String assigneeId, LocalDate dueDate,
            TaskStatus status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.assigneeId = assigneeId;
        this.dueDate = dueDate;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAssigneeId() {
        return assigneeId;
    }

    public void setAssigneeId(String assigneeId) {
        this.assigneeId = assigneeId;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }
}
