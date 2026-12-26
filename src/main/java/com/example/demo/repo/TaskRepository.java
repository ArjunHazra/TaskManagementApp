package com.example.demo.repo;

import com.example.demo.models.Task;
import com.example.demo.models.TaskPriority;
import com.example.demo.models.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {
    List<Task> findByUserId(Long userId);

    Optional<Task> findByIdAndUserId(Long taskId, Long userId);

    List<Task> findByUserIdAndStatus(
            Long userId, TaskStatus status);

    List<Task> findByUserIdAndPriority(
            Long userId, TaskPriority priority);

    List<Task> findByUserIdAndStatusAndPriority(
            Long userId,
            TaskStatus status,
            TaskPriority priority);
}
