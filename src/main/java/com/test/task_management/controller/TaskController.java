package com.test.task_management.controller;

import com.test.task_management.domain.TaskStatus;
import com.test.task_management.dto.TaskCreateDto;
import com.test.task_management.dto.TaskResponseDto;
import com.test.task_management.dto.TaskUpdateDto;
import com.test.task_management.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
//@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> create(@Valid @RequestBody TaskCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(dto));
    }

    @GetMapping("/{id}")
    public TaskResponseDto get(@PathVariable String id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public TaskResponseDto update(@PathVariable String id, @RequestBody TaskUpdateDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping
    public List<TaskResponseDto> list(
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.getAll(status, page, size);
    }
}
