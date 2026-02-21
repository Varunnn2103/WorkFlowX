package com.workflowx.dto;

import com.workflowx.entity.Priority;
import com.workflowx.entity.TaskStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class TaskResponse {

    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private Priority priority;
    private LocalDate dueDate;

    private Long projectId;
    private String assignedUserEmail;
}