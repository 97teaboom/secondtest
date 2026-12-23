package com.example.gitdemo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaskTest {

    @Test
    void trimsTitle() {
        Task task = new Task(1, "  learn git  ");

        assertEquals("learn git", task.getTitle());
    }

    @Test
    void rejectsBlankTitle() {
        assertThrows(IllegalArgumentException.class, () -> new Task(1, null));
        assertThrows(IllegalArgumentException.class, () -> new Task(1, "   "));
    }

    @Test
    void markDoneChangesStatus() {
        Task task = new Task(1, "write tests");

        assertFalse(task.isDone());
        task.markDone();
        assertTrue(task.isDone());
    }

    @Test
    void formatsAsText() {
        assertEquals("[ ] #2 write tests", new Task(2, "write tests").toString());

        Task doneTask = new Task(3, "read readme");
        doneTask.markDone();
        assertEquals("[x] #3 read readme", doneTask.toString());
    }
}
