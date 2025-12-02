package com.example.quanlyprojectxaydung.service.Project;

import com.example.quanlyprojectxaydung.bac.entity.ProjectBac;
import com.example.quanlyprojectxaydung.nam.entity.ProjectNam;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ProjectService {

    List<?> getAllProjects(String region);

    List<?> searchProjects(String projectName, String region);

    ResponseEntity<?> addProject(Object project, String region);

    ResponseEntity<?> updateProject(Object project, String region);

    ResponseEntity<?> deleteProject(int id, String region);

    Object getProjectById(int id, String region);
}
