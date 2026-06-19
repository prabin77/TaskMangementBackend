package com.contoller;

import com.model.Priority;
import com.model.Task;
import com.model.TaskStatus;
import com.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:4200")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<List<Task>> getTasks(@RequestParam Long userId){
        List<Task> data = taskService.getAllTasks(userId);
        return  ResponseEntity.ok().body(data);
    }

    @GetMapping("/{taskId}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long taskId, @RequestParam Long userId){
        Task data = taskService.getTaskById(taskId,userId);
        return ResponseEntity.ok().body(data);
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task, @RequestParam Long userId){
       Task data= taskService.createTask(task,userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(data);
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<Task> updateTask(@PathVariable Long taskId, @RequestBody Task task, @RequestParam Long userId){
        Task data = taskService.updateTask(taskId,task,userId);
        return new ResponseEntity<>(data,HttpStatus.OK);
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<String> deleteTask(@PathVariable Long taskId, @RequestParam Long userId){
        taskService.deleteTask(taskId,userId);
        return  ResponseEntity.ok("Task deleted successfully");
    }

    @GetMapping("/status")
    public ResponseEntity<List<Task>> getTaskByStatus(@RequestParam TaskStatus status,@RequestParam Long userId){
        List<Task> data = taskService.getTaskByStatus(status,userId);
        return ResponseEntity.ok().body(data);
    }

    @GetMapping("/priority")
    public ResponseEntity<List<Task>> getTaskByPriority(@RequestParam Priority priority, @RequestParam Long userId){
        List<Task> data = taskService.getTaskByPriority(priority,userId);
        return ResponseEntity.ok().body(data);
    }


}
