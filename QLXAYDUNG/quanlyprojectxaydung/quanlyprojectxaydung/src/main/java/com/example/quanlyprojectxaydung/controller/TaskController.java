package com.example.quanlyprojectxaydung.controller;

import com.example.quanlyprojectxaydung.service.Task.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

        @GetMapping
    public List<?> getAll(@RequestParam String region) {
        return taskService.getAllTasks(region);
    }
//    @GetMapping
//    public List<?> getByPhase(
//            @RequestParam String region,
//            @RequestParam int phaseId
//    ) {
//        return taskService.getTasksByPhase(region, phaseId);
//    }

    @GetMapping("/{id}")
    public Object getById(@PathVariable int id,
                          @RequestParam String region) {
        return taskService.getTaskById(id, region);
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody Object task,
                                 @RequestParam String region) {
        return taskService.addTask(task, region);
    }

    @PutMapping
    public ResponseEntity<?> update(@RequestBody Object task,
                                    @RequestParam String region) {
        return taskService.updateTask(task, region);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id,
                                    @RequestParam String region) {
        return taskService.deleteTask(id, region);
    }
}
