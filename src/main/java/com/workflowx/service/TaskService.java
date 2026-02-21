package com.workflowx.service;

import com.workflowx.dto.TaskRequest;
import com.workflowx.dto.TaskResponse;
import com.workflowx.entity.*;
import com.workflowx.exception.ForbiddenException;
import com.workflowx.exception.ResourceNotFoundException;
import com.workflowx.repository.ProjectRepository;
import com.workflowx.repository.TaskRepository;
import com.workflowx.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository,
                       ProjectRepository projectRepository,
                       UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    public TaskResponse createTask(TaskRequest request) {

        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found"));

        User assignedUser = userRepository.findById(request.getAssignedUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .project(project)
                .assignedUser(assignedUser)
                .status(TaskStatus.valueOf(request.getStatus()))
                .priority(Priority.valueOf(request.getPriority()))
                .dueDate(request.getDueDate())
                .build();

        return mapToResponse(taskRepository.save(task));
    }

    private TaskResponse mapToResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .priority(task.getPriority())
                .dueDate(task.getDueDate())
                .projectId(task.getProject().getId())
                .assignedUserEmail(task.getAssignedUser().getEmail())
                .build();
    }

    public TaskResponse updateStatus(Long taskId, String status, String userEmail) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        System.out.println("JWT email: " + userEmail);
        System.out.println("Owner email: " + task.getProject().getOwner().getEmail());
        System.out.println("Assigned email: " + task.getAssignedUser().getEmail());

        boolean isOwner = task.getProject().getOwner().getEmail().equals(userEmail);
        boolean isAssignee = task.getAssignedUser().getEmail().equals(userEmail);

        if (!isOwner && !isAssignee) {
            throw new ForbiddenException("You are not allowed to update this task");
        }

        task.setStatus(TaskStatus.valueOf(status));
        return mapToResponse(taskRepository.save(task));
    }


    public Page<TaskResponse> getTasks(Long projectId,
                                       String status,
                                       int page,
                                       int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Task> taskPage;
        if (status != null && !status.isBlank()) {
            taskPage = taskRepository.findByProjectIdAndStatus(
                    projectId,
                    TaskStatus.valueOf(status.toUpperCase()),
                    pageable
            );
        } else {
            taskPage = taskRepository.findByProjectId(projectId, pageable);
        }

        return taskPage.map(this::mapToResponse);
    }

}
