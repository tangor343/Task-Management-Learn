package com.kaibar.task_management_learn.tasks.controller;

import com.kaibar.task_management_learn.tasks.Task;
import com.kaibar.task_management_learn.tasks.service.TaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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


}
