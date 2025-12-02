package com.example.quanlyprojectxaydung.service.Task;

import com.example.quanlyprojectxaydung.bac.entity.TaskBac;
import com.example.quanlyprojectxaydung.bac.repository.TaskBacRepository;
import com.example.quanlyprojectxaydung.nam.entity.TaskNam;
import com.example.quanlyprojectxaydung.nam.repository.TaskNamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskBacRepository taskBacRepo;

    @Autowired
    private TaskNamRepository taskNamRepo;

        @Override
    public List<?> getAllTasks(String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            return taskBacRepo.findAll();
        } else {
            return taskNamRepo.findAll();
        }
    }
//    @Override
//    public List<?> getTasksByPhase(String region, int phaseId) {
//        if ("BAC".equalsIgnoreCase(region)) {
//            return taskBacRepo.findByPhaseId(phaseId);
//        } else {
//            return taskNamRepo.findByPhaseId(phaseId);
//        }
//    }


    @Override
    public Object getTaskById(int id, String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            return taskBacRepo.findById(id).orElse(null);
        } else {
            return taskNamRepo.findById(id).orElse(null);
        }
    }

    @Override
    public ResponseEntity<?> addTask(Object task, String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            taskBacRepo.save((TaskBac) task);
        } else {
            taskNamRepo.save((TaskNam) task);
        }
        return ResponseEntity.ok("Thêm task thành công");
    }

    @Override
    public ResponseEntity<?> updateTask(Object task, String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            taskBacRepo.save((TaskBac) task);
        } else {
            taskNamRepo.save((TaskNam) task);
        }
        return ResponseEntity.ok("Cập nhật task thành công");
    }

    @Override
    public ResponseEntity<?> deleteTask(int id, String region) {
        if ("BAC".equalsIgnoreCase(region)) {
            taskBacRepo.deleteById(id);
        } else {
            taskNamRepo.deleteById(id);
        }
        return ResponseEntity.ok("Xóa task thành công");
    }
}
