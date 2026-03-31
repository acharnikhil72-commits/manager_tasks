package com.example.task.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.task.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(String status);

    List<Task> findByPriority(String priority);
}
