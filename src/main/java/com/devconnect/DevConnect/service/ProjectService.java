package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.project.*;
import java.util.List;

public interface ProjectService {
    List<ProjectResponseDTO> getAllProjects();
    ProjectResponseDTO getProjectById(Long projectId);
    List<ProjectResponseDTO> getProjectsByDeveloperId(Long developerId);
    ProjectResponseDTO createProject(ProjectCreateRequestDTO request);
    ProjectResponseDTO replaceProject(Long projectId, ProjectUpdateRequestDTO request);
    ProjectResponseDTO patchProject(Long projectId, ProjectPatchRequestDTO request);
}
