package com.example.gitdemo;

/**
 * 根据编号查找任务失败时抛出。
 */
public class TaskNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public TaskNotFoundException(int id) {
        super("任务不存在: #" + id);
    }
}
