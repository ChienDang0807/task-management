package com.chiendt.taskmanager.dto.request;

public class GetAllUsersRequest {

    private final String name;
    private final int page;
    private final int size;

    public GetAllUsersRequest(String name, int page, int size) {
        this.name = name;
        this.page = page;
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public int getPage() {
        return page;
    }

    public int getSize() {
        return size;
    }
}
