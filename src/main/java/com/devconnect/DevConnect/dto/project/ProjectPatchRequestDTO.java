package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.model.ProjectStatus;
import com.fasterxml.jackson.annotation.JsonSetter;

public class ProjectPatchRequestDTO {
    private String title; private boolean titleSet;
    private String description; private boolean descriptionSet;
    private ProjectStatus status; private boolean statusSet;
    private Long ownerId; private boolean ownerIdSet;

    @JsonSetter("title") public void setTitle(String title) { this.title = title; titleSet = true; }
    @JsonSetter("description") public void setDescription(String description) { this.description = description; descriptionSet = true; }
    @JsonSetter("status") public void setStatus(ProjectStatus status) { this.status = status; statusSet = true; }
    @JsonSetter("ownerId") public void setOwnerId(Long ownerId) { this.ownerId = ownerId; ownerIdSet = true; }

    public String getTitle() { return title; } public String getDescription() { return description; }
    public ProjectStatus getStatus() { return status; } public Long getOwnerId() { return ownerId; }
    public boolean hasTitle() { return titleSet; } public boolean hasDescription() { return descriptionSet; }
    public boolean hasStatus() { return statusSet; } public boolean hasOwnerId() { return ownerIdSet; }
}
