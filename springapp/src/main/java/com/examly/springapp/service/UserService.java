package com.examly.springapp.service;

import com.examly.springapp.model.User;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {
    User addUser(User user);
    List<User> getAllUsers();
    User getUserById(Long id);
    User updateUser(Long id, User user);
    void deleteUser(Long id);
    List<User> getUsersByRole(String role);
    Page<User> getUsersPaginated(int page, int size);
}
