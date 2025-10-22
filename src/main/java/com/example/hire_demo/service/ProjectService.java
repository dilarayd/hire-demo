package com.example.hire_demo.service;

import com.example.hire_demo.entity.Project;

import java.util.List;
import java.util.Optional;

public interface ProjectService {
    Project saveProject(Project project);
    List<Project> getAllProjects();
    Optional<Project> getProjectById(Long id);
    void deleteProject(Long id);

}
