package com.workflowx.controller;

import com.workflowx.dto.TaskRequest;
import com.workflowx.dto.TaskResponse;
import com.workflowx.entity.Task;
import com.workflowx.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }

    @PostMapping
    public TaskResponse createTask(@RequestBody TaskRequest request){
        return taskService.createTask(request);
    }

    @PutMapping("/{taskId}/status")
    public TaskResponse updateStatus(@PathVariable Long taskId,
                             @RequestParam String status,
                             Authentication authentication) {

        String email = (String) authentication.getPrincipal();

        return taskService.updateStatus(taskId, status, email);
    }

    @GetMapping
    public Page<TaskResponse> getTasks(
            @RequestParam Long projectId,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return taskService.getTasks(projectId, status, page, size);
    }

}
