package com.examly.springapp.service;

import com.examly.springapp.model.TaskStatusLog;
import com.examly.springapp.repository.TaskStatusLogRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskStatusLogServiceImpl implements TaskStatusLogService {

    private final TaskStatusLogRepository repo;

    public TaskStatusLogServiceImpl(TaskStatusLogRepository repo) {
        this.repo = repo;
    }

    // ✅ ADD STATUS LOG
    @Override
    public TaskStatusLog addStatusLog(TaskStatusLog log) {
        return repo.save(log);
    }

    // ✅ GET ALL STATUS LOGS
    @Override
    public List<TaskStatusLog> getAllLogs() {
        return repo.findAll();
    }

    // ✅ GET STATUS LOG BY ID
    @Override
    public TaskStatusLog getLogById(Long id) {
        Optional<TaskStatusLog> log = repo.findById(id);
        return log.orElse(null);
    }

    // ✅ GET STATUS LOGS BY TASK ID
    @Override
    public List<TaskStatusLog> getLogsByTaskId(Long taskId) {
        return repo.findByTaskId(taskId);
    }

    // ✅ GET STATUS LOGS BY OLD STATUS (Day12)
    @Override
    public List<TaskStatusLog> getLogsByOldStatus(String oldStatus) {
        return repo.findByOldStatus(oldStatus);
    }
}
