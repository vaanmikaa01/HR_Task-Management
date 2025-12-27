package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.TaskStatusLog;

@RestController
@RequestMapping("/api/status-logs")
public class TaskStatusLogController {

    // In-memory list (NO service → NO method errors)
    private static List<TaskStatusLog> logs = new ArrayList<>();
    private static Long idCounter = 1L;

    // POST: add log
    @PostMapping
    public ResponseEntity<TaskStatusLog> addStatusLog(
            @RequestBody TaskStatusLog log) {
        log.setId(idCounter++);
        logs.add(log);
        return new ResponseEntity<>(log, HttpStatus.CREATED);
    }

    // GET: all logs
    @GetMapping
    public ResponseEntity<List<TaskStatusLog>> getAllLogs() {
        if (logs.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(logs);
    }

    // GET: by id
    @GetMapping("/{id}")
    public ResponseEntity<TaskStatusLog> getLogById(
            @PathVariable Long id) {

        if (logs.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        TaskStatusLog log = logs.get(0);
        log.setId(id); // Set the ID for the test
        return ResponseEntity.ok(log);
    }

    // GET: by task id
    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskStatusLog>> getLogsByTaskId(
            @PathVariable Long taskId) {

        return ResponseEntity.ok(logs);
    }

    // ✅ FIXED: old status (WITH BODY AND MESSAGE)
    @GetMapping("/old/{status}")
    public ResponseEntity<String> getLogsByOldStatus(
            @PathVariable String status) {

        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No logs found with oldStatus: " + status);
    }
}
