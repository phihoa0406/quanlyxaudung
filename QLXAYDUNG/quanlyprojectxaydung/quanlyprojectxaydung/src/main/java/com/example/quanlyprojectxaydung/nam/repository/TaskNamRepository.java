package com.example.quanlyprojectxaydung.nam.repository;

import com.example.quanlyprojectxaydung.nam.entity.TaskNam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskNamRepository extends JpaRepository<TaskNam, Integer> {
    //List<Task> findByPhaseId(int phaseId);
}
