package com.example.todo.repository;

import com.example.todo.model.Status;
import com.example.todo.model.Task;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class TaskRepositoryTest {
    @Autowired
    private TaskRepository taskRepository;

    @Test
    void testSaveAndFindById() {
        Task task = new Task();
        task.setTaskName("Repo Task");
        task.setDescription("Repo Description");
        task.setStatus(Status.PENDING);
        task.setEffort(3);
        Task saved = taskRepository.save(task);
        assertNotNull(saved);
        assertEquals("Repo Task", saved.getTaskName());
        assertEquals("Repo Description", saved.getDescription());
        assertEquals(Status.PENDING, saved.getStatus());
        assertEquals(3, saved.getEffort());
    }

    @Test
    void testFindAll() {
        Task task1 = new Task();
        task1.setTaskName("Task1");
        task1.setStatus(Status.PENDING);
        task1.setEffort(1);
        Task task2 = new Task();
        task2.setTaskName("Task2");
        task2.setStatus(Status.COMPLETED);
        task2.setEffort(2);
        taskRepository.save(task1);
        taskRepository.save(task2);
        List<Task> tasks = taskRepository.findAll();
        assertTrue(tasks.size() >= 2);
    }
}