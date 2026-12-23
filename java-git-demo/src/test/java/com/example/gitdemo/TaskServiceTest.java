package com.example.gitdemo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TaskServiceTest {

    private TaskService service;

    @BeforeEach
    void setUp() {
        service = new TaskService();
    }

    @Test
    void addsTasksWithIncreasingIds() {
        Task first = service.add("one");
        Task second = service.add("two");

        assertEquals(1, first.getId());
        assertEquals(2, second.getId());
        assertEquals(2, service.size());
    }

    @Test
    void invalidAddDoesNotConsumeId() {
        assertThrows(IllegalArgumentException.class, () -> service.add("   "));

        assertEquals(1, service.add("first").getId());
    }

    @Test
    void listReturnsSnapshot() {
        service.add("one");

        List<Task> snapshot = service.list();
        service.add("two");

        assertEquals(1, snapshot.size());
        assertEquals(2, service.list().size());
    }

    @Test
    void listIsUnmodifiable() {
        service.add("one");

        List<Task> list = service.list();

        assertThrows(UnsupportedOperationException.class, list::clear);
    }

    @Test
    void completesTask() {
        service.add("one");

        Task completed = service.complete(1);

        assertTrue(completed.isDone());
        assertTrue(service.list().get(0).isDone());
    }

    @Test
    void removesTask() {
        service.add("one");
        service.add("two");

        Task removed = service.remove(1);

        assertEquals("one", removed.getTitle());
        assertEquals(1, service.size());
        assertEquals(2, service.list().get(0).getId());
    }

    @Test
    void unknownIdThrows() {
        assertThrows(TaskNotFoundException.class, () -> service.complete(99));
        assertThrows(TaskNotFoundException.class, () -> service.remove(99));
    }

    @Test
    void clearResetsTasksAndIds() {
        service.add("one");

        service.clear();

        assertEquals(0, service.size());
        assertEquals(1, service.add("again").getId());
    }
}
