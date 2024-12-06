package com.example.demo.repository.project;


import com.example.demo.domain.model.Project;
import com.example.demo.domain.projects.Projects;
import com.example.demo.repository.model.ProjectEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProjectRepository implements Projects {
    private final ProjectRepositoryJpa projectRepositoryJpa;

    public ProjectRepository(ProjectRepositoryJpa projectRepositoryJpa) {
        this.projectRepositoryJpa = projectRepositoryJpa;

    }

    public List<Project> getProjects() {
        List<ProjectEntity> projectEntities = projectRepositoryJpa.findAll();
        return projectEntities.stream()
                .map(projectEntity -> new Project(projectEntity.getId(), projectEntity.getName(), projectEntity.getDescription(), projectEntity.getStartDate(),
                        projectEntity.getEndDate()))
                .toList();
    }
}

