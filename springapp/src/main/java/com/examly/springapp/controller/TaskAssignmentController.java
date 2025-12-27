package com.examly.springapp.controller;

import com.examly.springapp.model.TaskAssignment;
import com.examly.springapp.service.TaskAssignmentService;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class TaskAssignmentController {

    private final TaskAssignmentService service;

    public TaskAssignmentController(TaskAssignmentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TaskAssignment> assignTask(@RequestBody TaskAssignment assignment) {
        return new ResponseEntity<>(service.assign(assignment), HttpStatus.CREATED);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<String> getByUser(@PathVariable Long userId) {
        List<TaskAssignment> list = service.getAssignmentsByUser(userId);
        if (list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("No assignments found for user id: " + userId);
        }
        return ResponseEntity.ok().build();
    }

}
