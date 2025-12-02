package com.example.quanlyprojectxaydung.service.Task;

import org.springframework.http.ResponseEntity;

import java.util.List;

public interface TaskService {

    List<?> getAllTasks(String region);

    Object getTaskById(int id, String region);

    ResponseEntity<?> addTask(Object task, String region);

    ResponseEntity<?> updateTask(Object task, String region);

    ResponseEntity<?> deleteTask(int id, String region);
}
