package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/developers")
public class DeveloperProjectController {
    private final ProjectService projectService;

    public DeveloperProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/{developerId}/projects")
    public ResponseEntity<List<ProjectResponseDTO>> getProjects(@PathVariable Long developerId) {
        List<ProjectResponseDTO> projects = projectService.getProjectsByDeveloperId(developerId);
        if (projects == null) return ResponseEntity.notFound().build();
        if (projects.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(projects);
    }
}
