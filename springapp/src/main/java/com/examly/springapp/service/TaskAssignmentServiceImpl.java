package com.examly.springapp.service;

import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.repository.TaskAssignmentRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskAssignmentServiceImpl implements TaskAssignmentService {

    private final TaskAssignmentRepository repo;

    public TaskAssignmentServiceImpl(TaskAssignmentRepository repo) {
        this.repo = repo;
    }

    @Override
    public TaskAssignment assign(TaskAssignment assignment) {
        return repo.save(assignment);
    }

    @Override
    public List<TaskAssignment> getAssignmentsByUser(Long userId) {
        return repo.findByUserId(userId);
    }
}
