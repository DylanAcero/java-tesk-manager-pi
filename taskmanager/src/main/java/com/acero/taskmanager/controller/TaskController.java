package com.acero.taskmanager.controller;

import com.acero.taskmanager.model.Task;
import com.acero.taskmanager.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }
    //Obtener tareas
    @GetMapping
    public List<Task> getTasks() {
        return  service.getAllTasks();
    }
    //Crear tarea
    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return service.createTask(task);
    }
    //Eliminar tarea
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        service.deleteTask(id);
    }
}
