package com.example.hire_demo.service;

import com.example.hire_demo.entity.Candidate;

import java.util.List;
import java.util.Optional;

public interface CandidateService {
    Candidate saveCandidate(Candidate candidate);
    List<Candidate> getAllCandidates();
    Optional<Candidate> getCandidateById(Long id);
    void deleteCandidate(Long id);
}
