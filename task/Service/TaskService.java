package com.example.task.Service;

import java.util.List;

import com.example.task.model.Task;

public interface TaskService {
    Task createTask(Task task);

    List<Task> getAllTasks();

    Task getTaskById(Long id);

    Task updateTask(Long id, Task task);

    void deleteTask(Long id);

    List<Task> getByStatus(String status);

    List<Task> getByPriority(String priority);
}
