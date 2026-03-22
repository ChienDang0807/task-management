package com.chiendt.taskmanager.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import org.springframework.util.StringUtils;

import com.chiendt.taskmanager.constant.Constants;
import com.chiendt.taskmanager.constant.TaskStatus;
import com.chiendt.taskmanager.dto.TaskCreateInput;
import com.chiendt.taskmanager.dto.request.CreateTaskRequest;
import com.chiendt.taskmanager.dto.request.GetAllTasksRequest;
import com.chiendt.taskmanager.dto.response.TaskResponse;
import com.chiendt.taskmanager.entity.Task;
import com.chiendt.taskmanager.exception.ApiException;
import com.chiendt.taskmanager.mapper.TaskMapper;
import com.chiendt.taskmanager.repository.TaskRepository;
import com.chiendt.taskmanager.service.TaskService;
import com.chiendt.taskmanager.validator.TaskValidator;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final MongoTemplate mongoTemplate;
    private final TaskValidator taskValidator;
    private final TaskMapper taskMapper;

    public TaskServiceImpl(
            TaskRepository taskRepository,
            MongoTemplate mongoTemplate,
            TaskValidator taskValidator,
            TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.mongoTemplate = mongoTemplate;
        this.taskValidator = taskValidator;
        this.taskMapper = taskMapper;
    }

    @Override
    public TaskResponse create(CreateTaskRequest request) {
        TaskCreateInput validTask = taskValidator.validateForCreate(request);
        // save task
        Task task = taskRepository.save(taskMapper.toNewEntity(validTask));
        return taskMapper.toResponse(task);
    }

    @Override
    public TaskResponse updateStatus(String id, String statusRaw) {
        TaskStatus newStatus = taskValidator.parseRequiredStatus(statusRaw);
        taskValidator.validateTaskId(id);
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Không tìm thấy công việc"));

        TaskStatus current = task.getStatus();
        taskValidator.validateStatusTransition(current, newStatus);
        if (current == newStatus) {
            return taskMapper.toResponse(task);
        }

        task.setStatus(newStatus);
        return taskMapper.toResponse(taskRepository.save(task));
    }

    @Override
    public Page<TaskResponse> getAll(GetAllTasksRequest filter) {
        TaskStatus status = taskValidator.parseOptionalStatus(filter.getStatus());
        // build query
        Query query = buildQueryTasks(filter, status);

        Pageable pageable = PageRequest.of(
                filter.getPage(),
                filter.getSize(),
                Sort.by(Sort.Direction.ASC, Constants.TaskField.DUE_DATE));

        long total = mongoTemplate.count(query, Task.class);

        query.with(pageable);
        List<Task> content = mongoTemplate.find(query, Task.class);

        List<TaskResponse> response = content.stream()
                .map(taskMapper::toResponse)
                .toList();
        return new PageImpl<>(response, pageable, total);
    }

    @Override
    public TaskResponse getById(String id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Không tìm thấy công việc"));
        return taskMapper.toResponse(task);
    }

    private Query buildQueryTasks(GetAllTasksRequest filter, TaskStatus status) {
        Query query = new Query();
        if (StringUtils.hasText(filter.getAssigneeId())) {
            query.addCriteria(Criteria.where(Constants.TaskField.ASSIGNEE_ID).is(filter.getAssigneeId().trim()));
        }
        if (status != null) {
            query.addCriteria(Criteria.where(Constants.TaskField.STATUS).is(status));
        }
        if (filter.getDueDate() != null) {
            query.addCriteria(Criteria.where(Constants.TaskField.DUE_DATE).is(filter.getDueDate()));
        }
        return query;
    }
}
