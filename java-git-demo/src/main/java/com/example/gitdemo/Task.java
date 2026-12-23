package com.example.gitdemo;

/**
 * 一条待办任务。
 */
public final class Task {

    private final int id;
    private final String title;
    private boolean done;

    public Task(int id, String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("任务标题不能为空");
        }
        this.id = id;
        this.title = title.trim();
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isDone() {
        return done;
    }

    public void markDone() {
        this.done = true;
    }

    @Override
    public String toString() {
        return String.format("[%s] #%d %s", done ? "x" : " ", id, title);
    }
}
