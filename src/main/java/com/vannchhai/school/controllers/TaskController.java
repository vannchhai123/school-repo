package com.vannchhai.school.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vannchhai.school.dto.TaskRequest;
import com.vannchhai.school.model.Task;
import com.vannchhai.school.service.TaskService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/tasks")
public class
TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // @GetMapping
    // public List<Task> getAllTasks() {
    //     return taskService.findAll();
    // }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(@PathVariable Long id) {
        return taskService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Task> getTasks(
        @RequestParam(required = false) Boolean completed,
        @RequestParam(required = false) String search) {
            List<Task> allTasks = taskService.findAll();
            return allTasks.stream()
                    .filter(t -> completed == null || t.isCompleted() == completed)
                    .filter(t -> search == null || t.getTitle().toLowerCase().contains(search.toLowerCase()))
                    .toList();
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody TaskRequest request){
        Task task = taskService.create(request.getTitle(), request.getDescription());
        URI location = URI.create("/api/tasks/" + task.getId());
        return ResponseEntity.created(location).body(task);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody TaskRequest request) {
        return taskService.update(id, request.getTitle(), request.getDescription())
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Task> completeTask(@PathVariable Long id){
        return taskService.complete(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
