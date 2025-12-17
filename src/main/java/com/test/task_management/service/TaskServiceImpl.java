package com.test.task_management.service;

import com.test.task_management.domain.Task;
import com.test.task_management.domain.TaskStatus;
import com.test.task_management.dto.TaskCreateDto;
import com.test.task_management.dto.TaskResponseDto;
import com.test.task_management.dto.TaskUpdateDto;
import com.test.task_management.exception.TaskNotFoundException;
import com.test.task_management.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService{

    private final TaskRepository repository;

    @Override
    public TaskResponseDto create(TaskCreateDto dto) {
        Task task = Task.builder()
                .id(UUID.randomUUID().toString())
                .title(dto.getTitle())
                .description(dto.getDescription())
                .status(Optional.ofNullable(dto.getStatus()).orElse(TaskStatus.PENDING))
                .dueDate(dto.getDueDate())
                .build();
        return toDto(repository.save(task));
    }

    @Override
    public TaskResponseDto getById(String id) {
        return repository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    @Override
    public TaskResponseDto update(String id, TaskUpdateDto dto) {
        Task task = repository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));

        Optional.ofNullable(dto.getTitle()).ifPresent(task::setTitle);
        Optional.ofNullable(dto.getDescription()).ifPresent(task::setDescription);
        Optional.ofNullable(dto.getStatus()).ifPresent(task::setStatus);
        Optional.ofNullable(dto.getDueDate()).ifPresent(task::setDueDate);

        return toDto(repository.save(task));
    }

    @Override
    public void delete(String id) {
        if (!repository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        repository.deleteById(id);
    }

    @Override
    public List<TaskResponseDto> getAll(TaskStatus status, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findAll(pageable).stream()
                .filter(t -> status == null || t.getStatus() == status)
                .sorted(Comparator.comparing(Task::getDueDate))
                .map(this::toDto)
                .toList();
    }
    private TaskResponseDto toDto(Task task) {
        return TaskResponseDto.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .dueDate(task.getDueDate())
                .build();
    }
}
