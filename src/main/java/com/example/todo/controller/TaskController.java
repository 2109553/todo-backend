
package com.example.todo.controller;

import com.example.todo.model.Task;
import com.example.todo.service.TaskService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/todolist/api/v1/user")
public class TaskController {

    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping("/add-list")
    public Task create(@RequestBody Task t) {
        return service.create(t);
    }

    @GetMapping("/list/all")
    public List<Task> all() {
        return service.getAll();
    }

    @GetMapping("/list/{id}")
    public Task get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/update/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task task) {
        return service.update(id, task);
    }
}