package com.workflowx.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskRequest {

    private String title;
    private String description;
    private Long projectId;
    private Long assignedUserId;
    private String status;
    private String priority;
    private LocalDate dueDate;
}
