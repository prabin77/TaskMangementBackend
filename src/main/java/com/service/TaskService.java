package com.service;

import com.model.Task;
import com.model.TaskStatus;
import com.model.Priority;
import java.util.List;

public interface TaskService {
    List<Task> getAllTasks(Long userId);
    Task getTaskById(Long taskId, Long userId);
    Task createTask(Task taskRequest, Long userId);
    Task updateTask(Long taskId, Task taskRequest, Long userId);
    void  deleteTask(Long taskId, Long userId);
    List<Task> getTaskByStatus(TaskStatus status, Long userId);
    List<Task> getTaskByPriority(Priority priority, Long userId);

}
