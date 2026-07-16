package com.kaibar.task_management_learn.tasks.service;

import com.kaibar.task_management_learn.tasks.Task;
import com.kaibar.task_management_learn.tasks.TaskPriority;
import com.kaibar.task_management_learn.tasks.TaskStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class TaskService {

    private final Map<Long, Task> repository = new HashMap<>(Map.of(
            1L,
            new Task(
            1L,
            1L,
            2L,
            TaskStatus.CREATED,
            LocalDateTime.now(),
            LocalDateTime.now(),
            TaskPriority.HIGH
    ), 2L,
            new Task(
                    2L,
                    1L,
                    2L,
                    TaskStatus.IN_PROGRESS,
                    LocalDateTime.now(),
                    LocalDateTime.of(2026, 8, 12, 12, 30),
                    TaskPriority.HIGH
            ), 3L,
            new Task(
                    3L,
                    2L,
                    1L,
                    TaskStatus.DONE,
                    LocalDateTime.of(2026, 7, 13, 22, 34),
                    LocalDateTime.now(),
                    TaskPriority.HIGH
            )
    ));

    public TaskService() {
    }

    public List<Task> getAllTasks() {
        return repository.values().stream().toList();
    }

    public Task getTaskById(Long id) {

        Task task = repository.get(id);
        if(task != null) {
            return task;
        } else {
            throw new NoSuchElementException("Cannot find element by id=" + id);
        }


    }






}
