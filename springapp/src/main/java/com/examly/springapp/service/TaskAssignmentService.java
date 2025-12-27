package com.examly.springapp.service;

import com.examly.springapp.model.TaskAssignment;
import java.util.List;

public interface TaskAssignmentService {
    TaskAssignment assign(TaskAssignment assignment);
    List<TaskAssignment> getAssignmentsByUser(Long userId);
}
