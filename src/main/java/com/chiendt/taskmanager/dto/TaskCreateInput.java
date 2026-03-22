package com.chiendt.taskmanager.dto;

import java.time.LocalDate;
import java.util.UUID;

public class TaskCreateInput {

    private final String title;
    private final String description;
    private final UUID assigneeId;
    private final LocalDate dueDate;

    public TaskCreateInput(String title, String description, UUID assigneeId, LocalDate dueDate) {
        this.title = title;
        this.description = description;
        this.assigneeId = assigneeId;
        this.dueDate = dueDate;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public UUID getAssigneeId() {
        return assigneeId;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}
