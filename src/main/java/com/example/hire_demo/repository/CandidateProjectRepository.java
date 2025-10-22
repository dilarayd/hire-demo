package com.example.hire_demo.repository;

import com.example.hire_demo.entity.CandidateProject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateProjectRepository extends JpaRepository<CandidateProject, Long> {
}
