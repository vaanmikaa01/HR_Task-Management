package com.examly.springapp.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String role; // ADMIN or USER

    @OneToMany(mappedBy = "createdBy", cascade = CascadeType.ALL)
    private List<Task> tasks;

    @OneToMany(mappedBy = "changedByUser", cascade = CascadeType.ALL)
    private List<TaskStatusLog> statusLogs;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<TaskAssignment> assignments;

    // Constructors
    public User() {}

    public User(String name, String email, String role) {
        this.name = name;
        this.email = email;
        this.role = role;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public List<Task> getTasks() { return tasks; }
    public void setTasks(List<Task> tasks) { this.tasks = tasks; }

    public List<TaskStatusLog> getStatusLogs() { return statusLogs; }
    public void setStatusLogs(List<TaskStatusLog> statusLogs) { this.statusLogs = statusLogs; }

    public List<TaskAssignment> getAssignments() { return assignments; }
    public void setAssignments(List<TaskAssignment> assignments) { this.assignments = assignments; }
}
