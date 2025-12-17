package com.test.task_management.dto;

//import com.company.task.domain.TaskStatus;
import com.test.task_management.domain.TaskStatus;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskCreateDto {

    @NotBlank
    private String title;

    private String description;

    private TaskStatus status;

    @NotNull
    @Future
    private LocalDate dueDate;
}
