package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.project.*;
import com.devconnect.DevConnect.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {
    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public ResponseEntity<ProjectResponseDTO> create(@Valid @RequestBody ProjectCreateRequestDTO request) {
        ProjectResponseDTO response = projectService.createProject(request);
        if (response == null) return ResponseEntity.status(HttpStatus.CONFLICT).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponseDTO>> getAll() {
        List<ProjectResponseDTO> projects = projectService.getAllProjects();
        if (projects.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(projects);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> getById(@PathVariable Long id) {
        ProjectResponseDTO response = projectService.getProjectById(id);
        return response == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> replace(@PathVariable Long id,
                                                       @Valid @RequestBody ProjectUpdateRequestDTO request) {
        ProjectResponseDTO response = projectService.replaceProject(id, request);
        if (response == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponseDTO> patch(@PathVariable Long id,
                                                     @RequestBody ProjectPatchRequestDTO request) {
        ProjectResponseDTO response = projectService.patchProject(id, request);
        if (response == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/developer/{developerId}")
    public ResponseEntity<List<ProjectResponseDTO>> getByDeveloper(@PathVariable Long developerId) {
        List<ProjectResponseDTO> projects = projectService.getProjectsByDeveloperId(developerId);
        if (projects == null) return ResponseEntity.notFound().build();
        if (projects.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(projects);
    }
}
