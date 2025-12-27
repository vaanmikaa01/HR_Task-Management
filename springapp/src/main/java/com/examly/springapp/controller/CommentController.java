package com.examly.springapp.controller;

import com.examly.springapp.model.Comment;
import com.examly.springapp.service.CommentService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    private final CommentService service;

    public CommentController(CommentService service) {
        this.service = service;
    }

    @PostMapping("/{taskId}")
    public ResponseEntity<Comment> addComment(
            @PathVariable Long taskId,
            @RequestBody Comment comment) {

        return new ResponseEntity<>(service.addComment(comment), HttpStatus.CREATED);
    }
}
