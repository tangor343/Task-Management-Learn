package com.kaibar.task_management_learn.tasks.controller;

import com.kaibar.task_management_learn.tasks.Task;
import com.kaibar.task_management_learn.tasks.service.TaskService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/tasks")
public class TaskController {

    private static final Logger log = LoggerFactory.getLogger(TaskController.class);

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(
            @PathVariable("id") Long id
    ) {
            return ResponseEntity.status(200).body(service.getTaskById(id));
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
            return ResponseEntity.status(200).body(service.getAllTasks());
    }

    @PostMapping
    public ResponseEntity<Task> createTask(
          @Valid @RequestBody Task taskToCreate
    ) {
            return ResponseEntity.status(201).body(service.createTask(taskToCreate));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(
            @PathVariable("id") Long id,
            @Valid @RequestBody Task taskToUpdate
    ) {
            return ResponseEntity.status(200).body(service.updateTask(id, taskToUpdate));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable("id") Long id
    ) {
            service.deleteTask(id);
            return ResponseEntity.status(200).build();
    }

    @PostMapping("/{id}/start")
    public ResponseEntity<Task> startTask(
            @PathVariable("id") Long id
    ) {
            service.startTask(id);
            return ResponseEntity.status(200).body(service.getTaskById(id));
    }

    @PostMapping("{id}/complete")
    public ResponseEntity<Task> completeTask(
            @PathVariable("id") Long id
    ) {
        service.completeTask(id);
        return ResponseEntity.status(HttpStatus.OK).body(service.getTaskById(id));
    }

}
