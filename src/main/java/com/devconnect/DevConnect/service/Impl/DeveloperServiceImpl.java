package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.*;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class DeveloperServiceImpl implements DeveloperService {
    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    DeveloperServiceImpl(DeveloperRepository developerRepository, SkillRepository skillRepository) {
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    @Transactional
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return developerRepository.findAll().stream()
                .map(DeveloperResponseDTO::from)
                .toList();
    }

    @Override
    @Transactional
    public DeveloperResponseDTO getDeveloperByID(Long developerId) {
        return developerRepository.findById(developerId)
                .map(DeveloperResponseDTO::from)
                .orElse(null);
    }

    @Override
    @Transactional
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return developerRepository.findDevelopersBySkill(skill).stream()
                .map(DeveloperResponseDTO::from)
                .toList();
    }

    @Override
    @Transactional
    public DeveloperResponseDTO addDeveloper(CreateDeveloperRequestDTO request) {
        if (developerRepository.findByEmailOrPhoneNumber(request.getEmail(), request.getPhoneNumber()).isPresent()) {
            return null;
        }
        Developer developer = new Developer();
        applyCreate(developer, request);
        developer.setSkills(resolveSkills(request.getSkills()));
        return DeveloperResponseDTO.from(developerRepository.save(developer));
    }

    @Override
    @Transactional
    public DeveloperResponseDTO replaceDeveloper(Long developerId, UpdateDeveloperRequestDTO request) {
        Developer developer = developerRepository.findById(developerId).orElse(null);
        if (developer == null) return null;
        if (developerRepository.findByEmail(request.getEmail()).filter(d -> !d.getDeveloperId().equals(developerId)).isPresent()
                || developerRepository.findByPhoneNumber(request.getPhoneNumber()).filter(d -> !d.getDeveloperId().equals(developerId)).isPresent()) {
            return null;
        }
        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setCity(request.getCity());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        developer.setGithubInURL(request.getGitHubUrl());
        developer.setLinkedInURL(request.getLinkedInUrl());
        developer.setSkills(resolveSkills(request.getSkills()));
        return DeveloperResponseDTO.from(developerRepository.save(developer));
    }

    @Override
    @Transactional
    public DeveloperResponseDTO updateDeveloper(Long developerId, PatchDeveloperRequestDTO request) {
        Developer developer = developerRepository.findById(developerId).orElse(null);
        if (developer == null) return null;

        if (request.hasEmail() && request.getEmail() != null) {
            if (developerRepository.findByEmail(request.getEmail()).filter(d -> !d.getDeveloperId().equals(developerId)).isPresent()) return null;
        }
        if (request.hasPhoneNumber() && request.getPhoneNumber() != null) {
            if (developerRepository.findByPhoneNumber(request.getPhoneNumber()).filter(d -> !d.getDeveloperId().equals(developerId)).isPresent()) return null;
        }

        if (request.hasName() && request.getName() != null) developer.setName(request.getName());
        if (request.hasEmail() && request.getEmail() != null) developer.setEmail(request.getEmail());
        if (request.hasPhoneNumber() && request.getPhoneNumber() != null) developer.setPhoneNumber(request.getPhoneNumber());
        if (request.hasBio() && request.getBio() != null) developer.setBio(request.getBio());
        if (request.hasCity()) developer.setCity(request.getCity());
        if (request.hasYearsOfExperience() && request.getYearsOfExperience() != null) developer.setYearsOfExperience(request.getYearsOfExperience());
        if (request.hasGitHubUrl()) developer.setGithubInURL(request.getGitHubUrl());
        if (request.hasLinkedInUrl()) developer.setLinkedInURL(request.getLinkedInUrl());
        if (request.hasSkills()) developer.setSkills(resolveSkills(request.getSkills()));

        return DeveloperResponseDTO.from(developerRepository.save(developer));
    }

    private void applyCreate(Developer developer, CreateDeveloperRequestDTO request) {
        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setCity(request.getCity());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        developer.setGithubInURL(request.getGitHubUrl());
        developer.setLinkedInURL(request.getLinkedInUrl());
    }

    private List<Skill> resolveSkills(List<String> names) {
        if (names == null || names.isEmpty()) return new ArrayList<>();
        List<Skill> result = new ArrayList<>();
        for (String name : names) {
            if (name == null || name.isBlank()) continue;
            String trimmed = name.trim();
            Skill skill = skillRepository.findByNameIgnoreCase(trimmed).orElseGet(() -> {
                Skill created = new Skill(trimmed, "General");
                return skillRepository.save(created);
            });
            if (!result.contains(skill)) result.add(skill);
        }
        return result;
    }
}
