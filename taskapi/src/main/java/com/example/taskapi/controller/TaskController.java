package com.example.taskapi.controller;

import com.example.taskapi.dto.TaskCreateDTO;
import com.example.taskapi.model.Task;
import com.example.taskapi.repository.TaskRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@SecurityRequirement(name = "bearer-jwt")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @PostMapping
//    @PreAuthorize("hasAnyAuthority('SCOPE_ROLE_USER', 'SCOPE_ROLE_ADMIN')")
    public Task createTask(@Valid @RequestBody TaskCreateDTO taskDTO) {
        Task task = new Task();
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        return taskRepository.save(task);
    }

//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
//        if (!taskRepository.existsById(id)) {
//            return ResponseEntity.notFound().build();
//        }
//        taskRepository.deleteById(id);
//        return ResponseEntity.noContent().build();
//    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_ROLE_ADMIN')")
    public void deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
    }
}
