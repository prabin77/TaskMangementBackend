package com.service;

import com.model.*;
import com.repository.CategoryRepository;
import com.repository.TaskRepository;
import com.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskServiceImpl implements TaskService {
    private  final UserRepository userRepository;
    private  final TaskRepository taskRepository;
    private  final  CategoryRepository categoryRepository;

    public TaskServiceImpl(UserRepository userRepository, TaskRepository taskRepository , CategoryRepository categoryRepository) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.categoryRepository= categoryRepository;
    }

    @Override
    public List<Task> getAllTasks(Long userId) {
        List<Task> data =taskRepository.findByUserId(userId);
        return data;
    }

    @Override
    public Task getTaskById(Long taskId, Long userId) {
       Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("No task found"));
       if (!task.getUser().getId().equals(userId)){
           throw new RuntimeException("Unauthorized");
       }
        return task;
    }

    @Override
    public Task createTask(Task taskRequest, Long userId) {

        User user = userRepository.findById(userId).orElseThrow(()->new RuntimeException("User not found"));

        Optional<Task> existingTask = taskRepository.findByTitleAndUserId(taskRequest.getTitle(), userId);
        if (existingTask.isPresent()){
            throw new RuntimeException("Task already exists");
        }
        taskRequest.setUser(user);
        if (taskRequest.getCategory() != null && taskRequest.getCategory().getId() != null) {
            Category category = categoryRepository.findById(taskRequest.getCategory().getId())
                    .orElse(null);
            taskRequest.setCategory(category);
        }
       return taskRepository.save(taskRequest);
    }

    @Override
    public Task updateTask(Long taskId, Task taskRequest, Long userId) {

        Task existingTask = taskRepository.findById(taskId).orElseThrow(()->new RuntimeException("No task found"));
        if (!existingTask.getUser().getId().equals(userId)){
            throw new RuntimeException("UnAuthorized");
        }
        existingTask.setTitle(taskRequest.getTitle());
        existingTask.setStatus(taskRequest.getStatus());
        existingTask.setCategory(taskRequest.getCategory());
        existingTask.setDescription(taskRequest.getDescription());
        existingTask.setDueDate(taskRequest.getDueDate());
        existingTask.setPriority(taskRequest.getPriority());
        return taskRepository.save(existingTask);
    }

    @Override
    public void deleteTask(Long taskId, Long userId) {
    Task existingTask = taskRepository.findById(taskId).orElseThrow(()-> new RuntimeException("No Task Found"));
    if (!existingTask.getUser().getId().equals(userId)){
        throw new RuntimeException("UnAuthorized");
    }
    taskRepository.deleteById(existingTask.getId());
    }

    @Override
    public List<Task> getTaskByStatus(TaskStatus status, Long userId) {
     return taskRepository.findByStatusAndUserId(status,userId);

    }

    @Override
    public List<Task> getTaskByPriority(Priority priority, Long userId) {
    return taskRepository.findByPriorityAndUserId(priority,userId);
    }
}
