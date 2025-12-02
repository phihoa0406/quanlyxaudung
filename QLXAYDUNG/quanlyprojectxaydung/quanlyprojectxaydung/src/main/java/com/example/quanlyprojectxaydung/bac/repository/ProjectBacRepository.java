package com.example.quanlyprojectxaydung.bac.repository;

import com.example.quanlyprojectxaydung.bac.entity.ProjectBac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectBacRepository extends JpaRepository<ProjectBac, Integer> {
    // Tìm kiếm dự án theo tên (không phân biệt hoa thường)
    List<ProjectBac> findByProjectNameContainingIgnoreCase(String projectName);
}
