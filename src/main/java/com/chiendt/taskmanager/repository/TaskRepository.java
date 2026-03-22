package com.chiendt.taskmanager.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.chiendt.taskmanager.entity.Task;

public interface TaskRepository extends MongoRepository<Task, String> {
}
