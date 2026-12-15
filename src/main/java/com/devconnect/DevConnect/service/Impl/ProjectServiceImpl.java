package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.*;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.ProjectService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository, DeveloperRepository developerRepository) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
    }

    @Override
    @Transactional
    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll().stream().map(ProjectResponseDTO::from).toList();
    }

    @Override
    @Transactional
    public ProjectResponseDTO getProjectById(Long projectId) {
        return projectRepository.findById(projectId).map(ProjectResponseDTO::from).orElse(null);
    }

    @Override
    @Transactional
    public List<ProjectResponseDTO> getProjectsByDeveloperId(Long developerId) {
        if (developerRepository.findById(developerId).isEmpty()) return null;
        return projectRepository.findByDeveloperId(developerId).stream().map(ProjectResponseDTO::from).toList();
    }

    @Override
    @Transactional
    public ProjectResponseDTO createProject(ProjectCreateRequestDTO request) {
        return developerRepository.findById(request.getOwnerId()).map(owner -> {
            if (projectRepository.existsByTitleIgnoreCaseAndOwnerDeveloperId(request.getTitle(), owner.getDeveloperId())) {
                return null;
            }
            Project project = new Project();
            project.setTitle(request.getTitle());
            project.setDescription(request.getDescription());
            project.setStatus(request.getStatus());
            project.setOwner(owner);
            return ProjectResponseDTO.from(projectRepository.save(project));
        }).orElse(null);
    }

    @Override
    @Transactional
    public ProjectResponseDTO replaceProject(Long projectId, ProjectUpdateRequestDTO request) {
        Project project = projectRepository.findById(projectId).orElse(null);
        if (project == null) return null;
        var owner = developerRepository.findById(request.getOwnerId()).orElse(null);
        if (owner == null) return null;
        if (!project.getTitle().equalsIgnoreCase(request.getTitle())
                && projectRepository.existsByTitleIgnoreCaseAndOwnerDeveloperId(request.getTitle(), owner.getDeveloperId())) {
            return null;
        }
        project.setTitle(request.getTitle());
        project.setDescription(request.getDescription());
        project.setStatus(request.getStatus());
        project.setOwner(owner);
        return ProjectResponseDTO.from(projectRepository.save(project));
    }

    @Override
    @Transactional
    public ProjectResponseDTO patchProject(Long projectId, ProjectPatchRequestDTO request) {
        Project project = projectRepository.findById(projectId).orElse(null);
        if (project == null) return null;
        if (request.hasTitle() && request.getTitle() != null) project.setTitle(request.getTitle());
        if (request.hasDescription() && request.getDescription() != null) project.setDescription(request.getDescription());
        if (request.hasStatus() && request.getStatus() != null) project.setStatus(request.getStatus());
        if (request.hasOwnerId()) {
            if (request.getOwnerId() == null) return null;
            var owner = developerRepository.findById(request.getOwnerId()).orElse(null);
            if (owner == null) return null;
            project.setOwner(owner);
        }
        return ProjectResponseDTO.from(projectRepository.save(project));
    }
}
