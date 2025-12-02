package com.example.quanlyprojectxaydung.bac.repository;

import com.example.quanlyprojectxaydung.bac.entity.PhaseBac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhaseBacRepository extends JpaRepository<PhaseBac, Integer> {
    List<PhaseBac> findByProject_IdProject(int idProject);
}
