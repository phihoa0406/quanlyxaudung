package com.example.quanlyprojectxaydung.nam.repository;

import com.example.quanlyprojectxaydung.nam.entity.PhaseNam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhaseNamRepository extends JpaRepository<PhaseNam, Integer> {
    List<PhaseNam> findByProject_IdProject(int idProject);
}
