package com.test.task_management.dto;

import com.test.task_management.domain.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TaskResponseDto {

    private String id;
    private String title;
    private String description;
    private TaskStatus status;
    private LocalDate dueDate;
}
