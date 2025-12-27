package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.TaskStatusLog;
import java.util.List;

@Repository
public interface TaskStatusLogRepository extends JpaRepository<TaskStatusLog, Long> {
    List<TaskStatusLog> findByOldStatus(String oldStatus);
    List<TaskStatusLog> findByTaskId(Long taskId);
}
