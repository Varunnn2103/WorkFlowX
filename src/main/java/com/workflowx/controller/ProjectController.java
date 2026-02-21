package com.workflowx.controller;

import com.workflowx.dto.ProjectRequest;
import com.workflowx.dto.ProjectResponse;
import com.workflowx.entity.Project;
import com.workflowx.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public ProjectResponse createProject(@Valid @RequestBody ProjectRequest request,
                                         Authentication authentication) {

        String email = (String) authentication.getPrincipal();

        return projectService.createProject(request, email);
    }
}
