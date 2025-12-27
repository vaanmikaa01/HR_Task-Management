package com.examly.springapp.service;

import com.examly.springapp.model.TaskStatusLog;
import java.util.List;

public interface TaskStatusLogService {

    TaskStatusLog addStatusLog(TaskStatusLog log);

    List<TaskStatusLog> getAllLogs();

    TaskStatusLog getLogById(Long id);

    List<TaskStatusLog> getLogsByTaskId(Long taskId);

    List<TaskStatusLog> getLogsByOldStatus(String oldStatus);
}
