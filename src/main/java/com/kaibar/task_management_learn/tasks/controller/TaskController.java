package com.kaibar.task_management_learn.tasks.controller;

import com.kaibar.task_management_learn.tasks.Task;
import com.kaibar.task_management_learn.tasks.service.TaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.NoSuchElementException;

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
        try {
            log.info("Called method: getTaskById, id={}", id);
            return ResponseEntity.status(200).body(service.getTaskById(id));

        } finally {
            log.info("Method: getTaskById, id={} finished and returned: [{}]", id, service.getTaskById(id));
        }
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        try {
            log.info("Called method: getAllTasks");
            return ResponseEntity.status(200).body(service.getAllTasks());
        } finally {
            log.info("Method: getAllTasks finished");
        }
    }

    @PostMapping
    public ResponseEntity<Task> createTask(
           @RequestBody Task taskToCreate
    ) {
        try {
            log.info("Called method: createTask");
            return ResponseEntity.status(201).body(service.createTask(taskToCreate));
        } finally {
            log.info("Method: createTask finished");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTask(
            @PathVariable("id") Long id,
            @RequestBody Task taskToUpdate
    ) {

        try {
            log.info("Called method: updateTask, id={}", id);
            return ResponseEntity.status(200).body(service.updateTask(id, taskToUpdate));
        } catch (Exception e) {
            log.info("Method: updateTask, cannot update task id={}, reason={}", id, e.getMessage());

            if (e.getClass().getName().equals(jakarta.persistence.EntityNotFoundException.class.getName())) {
                return ResponseEntity.status(404).body(e.getMessage());
            }
            if (e.getClass().getName().equals(java.lang.IllegalStateException.class.getName())){
                return ResponseEntity.status(403).body(e.getMessage());
            }

            return ResponseEntity.status(500).build();
        }

        finally {
            log.info("Method: updateTask finished");
        }

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable("id") Long id
    ) {
        try {
            log.info("Called method: deleteTask, id={}", id);
            try {
                service.deleteTask(id);
            } catch (NoSuchElementException e) {
                log.info("Method: deleteTask, cannot find task id={}", id);
                return ResponseEntity.status(404).build();
            }
            return ResponseEntity.status(200).build();
        } finally {
            log.info("Method: deleteTask finished, id={}", id);
        }
    }

    @PostMapping("/{id}/start")
    public ResponseEntity<Task> startTask(
            @PathVariable("id") Long id
    ) {

        try {
            log.info("Called method: startTask, id={}", id);
            service.startTask(id);
            return ResponseEntity.status(200).body(service.getTaskById(id));
        } catch (NoSuchElementException e) {
            log.info("Method: startTask, cannot find task id={}", id);
            return ResponseEntity.status(404).build();
        } catch (IllegalStateException e) {
            log.info("Method: startTask, {}", e.getMessage());
            return ResponseEntity.status(403).build();
        } finally {
            log.info("Method: startTask finished, id={}", id);
        }

    }
}
