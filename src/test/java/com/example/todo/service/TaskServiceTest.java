package com.example.todo.service;

import com.example.todo.model.Status;
import com.example.todo.model.Task;
import com.example.todo.repository.TaskRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskService taskService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAll() {

        Task task1 = new Task();
        task1.setId(1L);
        task1.setTaskName("Task1");
        task1.setStatus(Status.PENDING);
        task1.setEffort(1);

        Task task2 = new Task();
        task2.setId(2L);
        task2.setTaskName("Task2");
        task2.setStatus(Status.COMPLETED);
        task2.setEffort(2);

        when(taskRepository.findAll()).thenReturn(Arrays.asList(task1, task2));

        assertEquals(2, taskService.getAll().size());
    }

    @Test
    void testGetById() {

        Task task = new Task();
        task.setId(1L);
        task.setTaskName("Task1");
        task.setStatus(Status.PENDING);
        task.setEffort(1);

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        Task result = taskService.get(1L);

        assertEquals("Task1", result.getTaskName());
    }

    @Test
    void testCreate() {

        Task task = new Task();
        task.setTaskName("New Task");
        task.setStatus(Status.PENDING);
        task.setEffort(5);

        when(taskRepository.save(task)).thenReturn(task);

        Task result = taskService.create(task);

        assertEquals("New Task", result.getTaskName());
    }

    @Test
    void testUpdate() {

        Task existingTask = new Task();
        existingTask.setId(1L);
        existingTask.setTaskName("Task1");
        existingTask.setStatus(Status.PENDING);
        existingTask.setEffort(1);

        Task requestTask = new Task();
        requestTask.setTaskName("Task1");
        requestTask.setStatus(Status.COMPLETED);
        requestTask.setEffort(2);

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(existingTask));

        when(taskRepository.save(existingTask))
                .thenReturn(existingTask);

        Task updated = taskService.update(1L, requestTask);

        assertEquals(Status.COMPLETED, updated.getStatus());
        assertEquals(2, updated.getEffort());
    }
}