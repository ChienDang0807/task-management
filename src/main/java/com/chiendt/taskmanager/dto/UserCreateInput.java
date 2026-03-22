package com.chiendt.taskmanager.dto;

public class UserCreateInput {

    private final String name;
    private final String email;

    public UserCreateInput(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
