package com.example.gitdemo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 内存中的待办任务管理，提供增删改查。
 */
public final class TaskService {

    private final List<Task> tasks = new ArrayList<Task>();
    private int nextId = 1;

    public Task add(String title) {
        Task task = new Task(nextId, title);
        nextId++;
        tasks.add(task);
        return task;
    }

    /**
     * 返回当前任务列表的快照，修改返回的列表不会影响内部数据。
     */
    public List<Task> list() {
        return Collections.unmodifiableList(new ArrayList<Task>(tasks));
    }

    public Task complete(int id) {
        Task task = find(id);
        task.markDone();
        return task;
    }

    public Task remove(int id) {
        Task task = find(id);
        tasks.remove(task);
        return task;
    }

    public void clear() {
        tasks.clear();
        nextId = 1;
    }

    public int size() {
        return tasks.size();
    }

    private Task find(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        throw new TaskNotFoundException(id);
    }
}
