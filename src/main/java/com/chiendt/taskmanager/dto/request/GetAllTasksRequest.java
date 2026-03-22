package com.chiendt.taskmanager.dto.request;

import java.time.LocalDate;

public class GetAllTasksRequest {

    private final String assigneeId;
    private final String status;
    private final LocalDate dueDate;
    private final int page;
    private final int size;

    public GetAllTasksRequest(String assigneeId, String status, LocalDate dueDate, int page, int size) {
        this.assigneeId = assigneeId;
        this.status = status;
        this.dueDate = dueDate;
        this.page = page;
        this.size = size;
    }

    public String getAssigneeId() {
        return assigneeId;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }
}
