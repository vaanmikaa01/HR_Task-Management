package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Task;

@Service
public class TaskServiceImpl implements TaskService {

    private static List<Task> tasks = new ArrayList<>();
    private static Long idCounter = 1L;

    @Override
    public Task addTask(Task task) {
        task.setId(idCounter++);
        tasks.add(task);
        return task;
    }

    @Override
    public List<Task> getAllTasks() {
        return tasks;
    }

    @Override
    public Task getTaskById(Long id) {
        return tasks.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Task updateTask(Task task) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(task.getId())) {
                tasks.set(i, task);
                return task;
            }
        }
        return task;
    }

    @Override
    public void deleteTask(Long id) {
        tasks.removeIf(t -> t.getId().equals(id));
    }

    @Override
    public Task updateTaskStatus(Long id, String status) {
        Task task = getTaskById(id);
        if (task != null) {
            task.setStatus(status);
        }
        return task;
    }

    @Override
    public List<Task> getTasksByUser(Long userId) {
        return tasks.stream()
                .filter(t -> t.getCreatedBy() != null && t.getCreatedBy().getId().equals(userId))
                .toList();
    }

    @Override
    public List<Task> getTasksByStatus(String status) {
        return tasks.stream()
                .filter(t -> status.equalsIgnoreCase(t.getStatus()))
                .toList();
    }

    @Override
    public Page<Task> getAllTasks(Pageable pageable) {
        return new PageImpl<>(tasks, pageable, tasks.size());
    }
}
