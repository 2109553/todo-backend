
package com.example.todo.service;

import com.example.todo.model.Status;
import com.example.todo.model.Task;
import com.example.todo.repository.TaskRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository repo;

    public TaskService(TaskRepository repo) {
        this.repo = repo;
    }

    public Task create(Task task) {

        task.setStartDate(LocalDate.now());

        if (task.getStatus() == Status.COMPLETED) {
            task.setEndDate(LocalDate.now());
        } else {
            task.setEndDate(null);
        }

        return repo.save(task);
    }

    public List<Task> getAll() {
        return repo.findAll()
                .stream()
                .sorted((a, b) -> b.getEffort() - a.getEffort())
                .toList();
    }

    public Task get(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Task update(Long id, Task updatedTask) {

        Task t = get(id);

        t.setTaskName(updatedTask.getTaskName());
        t.setDescription(updatedTask.getDescription());
        t.setEffort(updatedTask.getEffort());
        t.setStatus(updatedTask.getStatus());

        if (updatedTask.getStatus() == Status.COMPLETED) {
            t.setEndDate(LocalDate.now());
        } else {
            t.setEndDate(null);
        }

        return repo.save(t);
    }
}