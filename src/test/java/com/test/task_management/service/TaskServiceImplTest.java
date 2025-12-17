package com.test.task_management.service;

import com.test.task_management.domain.Task;
import com.test.task_management.domain.TaskStatus;
import com.test.task_management.dto.TaskCreateDto;
import com.test.task_management.dto.TaskResponseDto;
import com.test.task_management.exception.TaskNotFoundException;
import com.test.task_management.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

public class TaskServiceImplTest {
    @Mock
    TaskRepository repository;

    @InjectMocks
    TaskServiceImpl service;

    Task task;


    @BeforeEach
    void setup() {
        task = Task.builder()
                .id("1")
                .title("Task")
                .status(TaskStatus.PENDING)
                .dueDate(LocalDate.now().plusDays(1))
                .build();
    }
    @Test
    void createTask() {
        when(repository.save(any())).thenReturn(task);
        TaskResponseDto response = service.create(
                TaskCreateDto.builder()
                        .title("Task")
                        .dueDate(LocalDate.now().plusDays(1))
                        .build());
        assertEquals("Task", response.getTitle());
    }
    @Test
    void getTaskNotFound() {
        when(repository.findById("1")).thenReturn(Optional.empty());
        assertThrows(TaskNotFoundException.class, () -> service.getById("1"));
    }

}
