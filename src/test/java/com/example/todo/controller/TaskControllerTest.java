package com.example.todo.controller;

import com.example.todo.model.Task;
import com.example.todo.model.Status;
import com.example.todo.service.TaskService;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskControllerTest {

    @Mock
    private TaskService taskService;

    @InjectMocks
    private TaskController taskController;

    public TaskControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAll() {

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

        when(taskService.getAll()).thenReturn(Arrays.asList(task1, task2));

        List<Task> result = taskController.all();

        assertEquals(2, result.size());
        assertEquals("Task1", result.get(0).getTaskName());
        assertEquals("Task2", result.get(1).getTaskName());
    }

    @Test
    void testGet() {

        Task task = new Task();
        task.setId(1L);
        task.setTaskName("Task1");
        task.setStatus(Status.PENDING);
        task.setEffort(1);

        when(taskService.get(1L)).thenReturn(task);

        Task result = taskController.get(1L);

        assertEquals("Task1", result.getTaskName());
        assertEquals(Status.PENDING, result.getStatus());
    }

    @Test
    void testCreate() {

        Task task = new Task();
        task.setTaskName("New Task");
        task.setStatus(Status.PENDING);
        task.setEffort(5);

        when(taskService.create(task)).thenReturn(task);

        Task result = taskController.create(task);

        assertEquals("New Task", result.getTaskName());
        assertEquals(Status.PENDING, result.getStatus());
    }

    @Test
    void testUpdate() {

        Task requestTask = new Task();
        requestTask.setTaskName("Task1");
        requestTask.setStatus(Status.COMPLETED);
        requestTask.setEffort(2);

        Task responseTask = new Task();
        responseTask.setId(1L);
        responseTask.setTaskName("Task1");
        responseTask.setStatus(Status.COMPLETED);
        responseTask.setEffort(2);

        when(taskService.update(1L, requestTask)).thenReturn(responseTask);

        Task result = taskController.update(1L, requestTask);

        assertEquals("Task1", result.getTaskName());
        assertEquals(Status.COMPLETED, result.getStatus());
    }
}