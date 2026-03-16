package com.example.todo.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskTest {
    @Test
    void testTaskSettersAndGetters() {
        Task task = new Task();
        task.setTaskName("Test Task");
        task.setDescription("Test Description");
        task.setStartDate(java.time.LocalDate.of(2026, 3, 11));
        task.setEndDate(java.time.LocalDate.of(2026, 3, 12));
        task.setStatus(Status.PENDING);
        task.setEffort(5);
        assertEquals("Test Task", task.getTaskName());
        assertEquals("Test Description", task.getDescription());
        assertEquals(java.time.LocalDate.of(2026, 3, 11), task.getStartDate());
        assertEquals(java.time.LocalDate.of(2026, 3, 12), task.getEndDate());
        assertEquals(Status.PENDING, task.getStatus());
        assertEquals(5, task.getEffort());
    }
}