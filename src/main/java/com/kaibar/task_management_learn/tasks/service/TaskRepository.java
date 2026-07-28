package com.kaibar.task_management_learn.tasks.service;

import com.kaibar.task_management_learn.tasks.TaskEntity;
import com.kaibar.task_management_learn.tasks.TaskPriority;
import com.kaibar.task_management_learn.tasks.TaskStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TaskRepository extends JpaRepository<TaskEntity, Long> {

    @Query("""
    SELECT COUNT(t.assignedUserId)
    FROM TaskEntity t
    WHERE t.assignedUserId = :assignedUserId AND t.status = 'IN_PROGRESS'
    """)
    Long checkAmountOfTasks(
        @Param("assignedUserId") Long assignedUserId
    );

    @Query("""
    SELECT t
    FROM TaskEntity t
    WHERE (:creatorId IS NULL OR t.creatorId = :creatorId)
    AND   (:assignedUserId IS NULL OR t.assignedUserId = :assignedUserId)
    AND   (:taskStatus IS NULL OR t.status = :taskStatus)
    AND   (:taskPriority IS NULL OR t.priority = :taskPriority)
    """)
    List<TaskEntity> searchAllByFilter(
            @Param("creatorId") Long creatorId,
            @Param("assignedUserId") Long assignedUserId,
            @Param("taskStatus") TaskStatus taskStatus,
            @Param("taskPriority") TaskPriority taskPriority,
            Pageable pageable
    );

}
