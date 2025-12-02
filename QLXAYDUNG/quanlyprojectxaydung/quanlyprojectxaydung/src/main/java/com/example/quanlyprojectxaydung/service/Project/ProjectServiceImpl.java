package com.example.quanlyprojectxaydung.service.Project;

import com.example.quanlyprojectxaydung.bac.entity.ProjectBac;
import com.example.quanlyprojectxaydung.bac.repository.ProjectBacRepository;
import com.example.quanlyprojectxaydung.nam.entity.ProjectNam;
import com.example.quanlyprojectxaydung.nam.repository.ProjectNamRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectBacRepository projectBacRepo;

    @Autowired
    private ProjectNamRepository projectNamRepo;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    public List<?> getAllProjects(String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            return projectBacRepo.findAll();
        } else {
            return projectNamRepo.findAll();
        }
    }

    @Override
    public List<?> searchProjects(String projectName, String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            return projectBacRepo.findByProjectNameContainingIgnoreCase(projectName);
        } else {
            return projectNamRepo.findByProjectNameContainingIgnoreCase(projectName);
        }
    }

//    @Override
//    public ResponseEntity<?> addProject(Object project, String region) {
//        if ("BAC".equalsIgnoreCase(region)) {
//            projectBacRepo.save((ProjectBac) project);
//        } else {
//            projectNamRepo.save((ProjectNam) project);
//        }
//        return ResponseEntity.ok("Thêm project thành công");
//    }
@Override
public ResponseEntity<?> addProject(Object project, String region) {
    try {
        // Convert Object -> Map
        Map<String, Object> map = objectMapper.convertValue(project, Map.class);

        if ("BAC".equalsIgnoreCase(region)) {

            // Convert JSON map -> ProjectBac
            ProjectBac p = objectMapper.convertValue(map, ProjectBac.class);

            projectBacRepo.save(p);

        } else {

            // Convert JSON map -> ProjectNam
            ProjectNam p = objectMapper.convertValue(map, ProjectNam.class);

            projectNamRepo.save(p);
        }

        return ResponseEntity.ok("Thêm dự án thành công!");

    } catch (Exception e) {
        e.printStackTrace();
        return ResponseEntity.badRequest().body("Lỗi khi thêm dự án");
    }
}


    @Override
    public ResponseEntity<?> updateProject(Object project, String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            projectBacRepo.save((ProjectBac) project);
        } else {
            projectNamRepo.save((ProjectNam) project);
        }
        return ResponseEntity.ok("Cập nhật project thành công");
    }

    @Override
    public ResponseEntity<?> deleteProject(int id, String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            projectBacRepo.deleteById(id);
        } else {
            projectNamRepo.deleteById(id);
        }
        return ResponseEntity.ok("Xóa project thành công");
    }

    @Override
    public Object getProjectById(int id, String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            return projectBacRepo.findById(id).orElse(null);
        } else {
            return projectNamRepo.findById(id).orElse(null);
        }
    }
}
