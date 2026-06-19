package com.repository;

import com.model.Category;
import com.model.Priority;
import com.model.Task;
import com.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long > {
    List<Task> findByUserId(Long userId);
    Optional<Task> findByTitleAndUserId(String title, Long userId);
    List<Task> findByStatusAndUserId(TaskStatus status, Long userId);
    List<Task> findByPriorityAndUserId(Priority priority , Long UserId);
}
