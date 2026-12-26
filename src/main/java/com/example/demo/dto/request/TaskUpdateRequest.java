package com.example.demo.dto.request;

import com.example.demo.models.TaskPriority;
import com.example.demo.models.TaskStatus;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskUpdateRequest {
    @Size(max = 100, message = "Title cannot exceed 100 characters")
    private String title;

    private String description;

    private TaskStatus status;

    private TaskPriority priority;

    private LocalDate dueDate;
}
