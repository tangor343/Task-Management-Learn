package com.kaibar.task_management_learn.tasks.service;

import com.kaibar.task_management_learn.tasks.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TaskRepository extends JpaRepository<TaskEntity, Long> {

    @Query("""
    SELECT COUNT(t.assignedUserId)
    FROM TaskEntity t
    WHERE t.assignedUserId = :assignedUserId AND t.status = 'IN_PROGRESS'
    """)
    Long checkAmountOfTasks(
        @Param("assignedUserId") Long assignedUserId
    );


}
