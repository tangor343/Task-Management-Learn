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
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final AtomicLong atomicCounter = new AtomicLong();

    private final Map<Long, Task> repository = new HashMap<>(Map.of(
            atomicCounter.addAndGet(1),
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
                    atomicCounter.addAndGet(1),
                    1L,
                    2L,
                    TaskStatus.IN_PROGRESS,
                    LocalDateTime.now(),
                    LocalDateTime.of(2026, 8, 12, 12, 30),
                    TaskPriority.HIGH
            ), 3L,
            new Task(
                    atomicCounter.addAndGet(1),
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


    public Task createTask(Task taskToCreate) {
        var createdTask = new Task(
                atomicCounter.addAndGet(1),
                taskToCreate.creatorId(),
                taskToCreate.assignedUserId(),
                TaskStatus.CREATED,
                LocalDateTime.now(),
                taskToCreate.deadlineDate(),
                taskToCreate.priority()
        );

        repository.put(createdTask.id(), createdTask);

        return createdTask;

    }

    public Task updateTask(Long id, Task taskToUpdate) {

        var task = repository.get(id);

        if(task != null) {

            if (task.status() != TaskStatus.DONE || taskToUpdate.status().equals(TaskStatus.IN_PROGRESS)) {

                var updatedTask = new Task(
                        task.id(),
                        task.creatorId(),
                        taskToUpdate.assignedUserId(),
                        taskToUpdate.status(),
                        taskToUpdate.deadlineDate(),
                        task.createDateTime(),
                        taskToUpdate.priority()
                );

                repository.put(task.id(), updatedTask);

                return updatedTask;

            } else {
                throw new IllegalStateException("Cannot update completed task");
            }

        } else {
            throw new NoSuchElementException("Cannot find element by id=" + id);
        }


    }

    public void deleteTask(Long id) {
        if(repository.get(id) != null) {
            repository.remove(id);
        } else {
            throw new NoSuchElementException("Cannot find element by id=" + id);
        }
    }
}
