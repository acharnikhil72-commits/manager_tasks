package com.example.task.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.task.Repository.TaskRepository;
import com.example.task.model.Task;

@Service

public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task getTaskById(Long id) {
        return taskRepository.findById(id).orElse(null);

    }

    public Task updateTask(Long id, Task updated) {
        Task existing = taskRepository.findById(id).orElse(null);
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setPriority(updated.getPriority());
        return taskRepository.save(existing);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    public List<Task> getByStatus(String status) {
        return taskRepository.findByStatus(status);
    }

    public List<Task> getByPriority(String priority) {
        return taskRepository.findByPriority(priority);
    }
}
