package com.example.quanlyprojectxaydung.controller;

import com.example.quanlyprojectxaydung.service.Project.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @GetMapping
    public List<?> getAll(@RequestParam String region) {
        return projectService.getAllProjects(region);
    }

    @GetMapping("/search")
    public List<?> search(@RequestParam String projectName,
                          @RequestParam String region) {
        return projectService.searchProjects(projectName, region);
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody Object project,
                                 @RequestParam String region) {
        return projectService.addProject(project, region);
    }

    @PutMapping
    public ResponseEntity<?> update(@RequestBody Object project,
                                    @RequestParam String region) {
        return projectService.updateProject(project, region);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id,
                                    @RequestParam String region) {
        return projectService.deleteProject(id, region);
    }

    @GetMapping("/{id}")
    public Object getById(@PathVariable int id,
                          @RequestParam String region) {
        return projectService.getProjectById(id, region);
    }
}
