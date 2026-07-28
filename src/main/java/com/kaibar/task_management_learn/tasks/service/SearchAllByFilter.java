package com.kaibar.task_management_learn.tasks.service;

import com.kaibar.task_management_learn.tasks.TaskPriority;
import com.kaibar.task_management_learn.tasks.TaskStatus;

public record SearchAllByFilter (
        Long creatorId,
        Long assignedUserId,
        TaskStatus taskStatus,
        TaskPriority taskPriority,
        Integer pageSize,
        Integer pageNumber
){
}
