package com.example.quanlyprojectxaydung.nam.repository;

import com.example.quanlyprojectxaydung.nam.entity.ProjectNam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectNamRepository extends JpaRepository<ProjectNam, Integer> {
    // Tìm kiếm dự án theo tên (không phân biệt hoa thường)
    List<ProjectNam> findByProjectNameContainingIgnoreCase(String projectName);
}
