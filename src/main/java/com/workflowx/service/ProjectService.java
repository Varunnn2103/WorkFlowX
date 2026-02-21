package com.workflowx.service;

import com.workflowx.dto.ProjectRequest;
import com.workflowx.dto.ProjectResponse;
import com.workflowx.entity.Project;
import com.workflowx.entity.User;
import com.workflowx.exception.ForbiddenException;
import com.workflowx.exception.ResourceNotFoundException;
import com.workflowx.repository.ProjectRepository;
import com.workflowx.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectService(ProjectRepository projectRepository,
                          UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    public ProjectResponse createProject(ProjectRequest request, String userEmail) {

        User owner = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Project project = Project.builder()
                .name(request.getName())
                .description(request.getDescription())
                .owner(owner)
                .build();

        return mapToResponse(projectRepository.save(project));
    }


    private ProjectResponse mapToResponse(Project project) {
        return ProjectResponse.builder()
                .id(project.getId())
                .name(project.getName())
                .description(project.getDescription())
                .ownerEmail(project.getOwner().getEmail())
                .build();
    }

    public Project getProjectIfOwner(Long projectId, String userEmail) {

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        if (!project.getOwner().getEmail().equals(userEmail)) {
            throw new ForbiddenException("You are not the owner of this project");
        }

        return project;
    }

}

