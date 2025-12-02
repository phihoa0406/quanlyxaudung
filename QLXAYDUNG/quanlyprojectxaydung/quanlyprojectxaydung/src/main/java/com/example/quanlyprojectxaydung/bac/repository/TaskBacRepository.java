package com.example.quanlyprojectxaydung.bac.repository;

import com.example.quanlyprojectxaydung.bac.entity.TaskBac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskBacRepository extends JpaRepository<TaskBac, Integer> {
    //List<Task> findByPhaseId(int phaseId);

}
