package com.test.task_management.service;

import com.test.task_management.domain.TaskStatus;
import com.test.task_management.dto.TaskCreateDto;
import com.test.task_management.dto.TaskResponseDto;
import com.test.task_management.dto.TaskUpdateDto;

import java.util.List;

public interface TaskService {
    TaskResponseDto create(TaskCreateDto dto);

    TaskResponseDto getById(String id);

    TaskResponseDto update(String id, TaskUpdateDto dto);

    void delete(String id);

    List<TaskResponseDto> getAll(TaskStatus status, int page, int size);
}
