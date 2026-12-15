package com.devconnect.DevConnect.dto.developer;

import com.fasterxml.jackson.annotation.JsonSetter;
import jakarta.validation.constraints.*;
import java.util.List;

public class PatchDeveloperRequestDTO {
    private String name; private boolean nameSet;
    private String email; private boolean emailSet;
    private String phoneNumber; private boolean phoneNumberSet;
    private String bio; private boolean bioSet;
    private String city; private boolean citySet;
    private Double yearsOfExperience; private boolean yearsOfExperienceSet;
    private String gitHubUrl; private boolean gitHubUrlSet;
    private String linkedInUrl; private boolean linkedInUrlSet;
    private List<String> skills; private boolean skillsSet;

    @JsonSetter("name") public void setName(String name) { this.name = name; nameSet = true; }
    @JsonSetter("email") public void setEmail(String email) { this.email = email; emailSet = true; }
    @JsonSetter("phoneNumber") public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; phoneNumberSet = true; }
    @JsonSetter("bio") public void setBio(String bio) { this.bio = bio; bioSet = true; }
    @JsonSetter("city") public void setCity(String city) { this.city = city; citySet = true; }
    @JsonSetter("yearsOfExperience") public void setYearsOfExperience(Double yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; yearsOfExperienceSet = true; }
    @JsonSetter("gitHubUrl") public void setGitHubUrl(String gitHubUrl) { this.gitHubUrl = gitHubUrl; gitHubUrlSet = true; }
    @JsonSetter("linkedInUrl") public void setLinkedInUrl(String linkedInUrl) { this.linkedInUrl = linkedInUrl; linkedInUrlSet = true; }
    @JsonSetter("skills") public void setSkills(List<String> skills) { this.skills = skills; skillsSet = true; }

    public String getName() { return name; } public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; } public String getBio() { return bio; }
    public String getCity() { return city; } public Double getYearsOfExperience() { return yearsOfExperience; }
    public String getGitHubUrl() { return gitHubUrl; } public String getLinkedInUrl() { return linkedInUrl; }
    public List<String> getSkills() { return skills; }
    public boolean hasName() { return nameSet; } public boolean hasEmail() { return emailSet; }
    public boolean hasPhoneNumber() { return phoneNumberSet; } public boolean hasBio() { return bioSet; }
    public boolean hasCity() { return citySet; } public boolean hasYearsOfExperience() { return yearsOfExperienceSet; }
    public boolean hasGitHubUrl() { return gitHubUrlSet; } public boolean hasLinkedInUrl() { return linkedInUrlSet; }
    public boolean hasSkills() { return skillsSet; }
}
