package com.example.hire_demo.mapper;

import com.example.hire_demo.dto.CandidateProjectDTO;
import com.example.hire_demo.entity.CandidateProject;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CandidateProjectMapper {

    @Mapping(target = "candidateName",
            expression = "java(entity.getCandidate().getFirstName() + \" \" + entity.getCandidate().getLastName())")
    @Mapping(target = "projectName", source = "project.name")
    @Mapping(target = "status", expression = "java(entity.getStatus().name())")
    CandidateProjectDTO toDTO(CandidateProject entity);

}
