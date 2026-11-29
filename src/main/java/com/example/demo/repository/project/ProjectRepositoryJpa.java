package com.example.demo.repository.project;

import com.example.demo.repository.model.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepositoryJpa extends JpaRepository<ProjectEntity, Long> {
}