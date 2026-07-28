package com.kaibar.task_management_learn.tasks.service;

import com.kaibar.task_management_learn.tasks.*;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repository;

    private final TaskMapper mapper;


    public TaskService(TaskRepository repository, TaskMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<Task> getAllTasksByFilter(SearchAllByFilter filter) {

        int pageSize = filter.pageSize() != null
                ? filter.pageSize() : 10;

        int pageNumber = filter.pageNumber() != null
                ? filter.pageNumber() : 0;

        Pageable pageable = Pageable.ofSize(pageSize).withPage(pageNumber);

        List<TaskEntity> tasks = repository.searchAllByFilter(
                filter.creatorId(),
                filter.assignedUserId(),
                filter.taskStatus(),
                filter.taskPriority(),
                pageable
        );

        return tasks.stream().map(mapper::toDomain).toList();

    }

    public Task getTaskById(Long id) {

        TaskEntity task = repository
                .findById(id)
                .orElseThrow(
                        () -> new EntityNotFoundException("Cannot find task by id=" + id)
                );

        return mapper.toDomain(task);

    }


    public Task createTask(Task taskToCreate) {

        var createdTask = mapper.toEntity(taskToCreate);
        createdTask.setCreateDateTime(LocalDateTime.now());
        createdTask.setStatus(TaskStatus.CREATED);

        repository.save(createdTask);

        return mapper.toDomain(createdTask);

    }

    @Transactional
    public Task updateTask(Long id, Task taskToUpdate) {

        var task = repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Cannot find element by id=" + id));

            if (task.getStatus() != TaskStatus.DONE || taskToUpdate.status().equals(TaskStatus.IN_PROGRESS)) {

                var updatedTask = new Task(
                        task.getId(),
                        task.getCreatorId(),
                        taskToUpdate.assignedUserId(),
                        taskToUpdate.status(),
                        taskToUpdate.deadlineDate(),
                        task.getCreateDateTime(),
                        taskToUpdate.priority(),
                        taskToUpdate.doneDateTime()
                );

                repository.save(mapper.toEntity(updatedTask));

                return updatedTask;

            } else {
                throw new IllegalStateException("Cannot update completed task");
            }

    }

    public void deleteTask(Long id) {

            repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Cannot find element by id=" + id));
            repository.deleteById(id);

    }

    @Transactional
    public void startTask(Long id) {

        var task = repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Cannot find element by id=" + id));
        if(task.getAssignedUserId() != null) {
            Long amountOfActiveTasks = repository.checkAmountOfTasks(task.getAssignedUserId());
            if(amountOfActiveTasks < 5) {
                task.setStatus(TaskStatus.IN_PROGRESS);
            }else {
                throw new IllegalStateException("User you are trying to assign a task to has reached amount of active tasks limit");
            }
        } else {
            throw new IllegalStateException("Task must have an assigned user before starting");
        }

    }

    @Transactional
    public void completeTask(Long id) {

        var task = repository.findById(id).orElseThrow(() -> new EntityNotFoundException("Cannot find element by id=" + id));

        if(task.getAssignedUserId() != null
        && task.getDeadlineDate() != null
        && task.getCreateDateTime() != null
        ) {
            if (!task.getStatus().equals(TaskStatus.DONE)) {
                task.setDoneDateTime(LocalDateTime.now());
                task.setStatus(TaskStatus.DONE);
            } else {
                throw new IllegalStateException("Task is already completed");
            }
        } else {
            throw new IllegalStateException("Task fields must be fully completed before completing the task");
        }

    }
}
