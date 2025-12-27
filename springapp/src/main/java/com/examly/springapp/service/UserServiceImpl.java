package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repo;
    public UserServiceImpl(UserRepository repo) { this.repo = repo; }

    public User addUser(User user) { return repo.save(user); }

    public List<User> getAllUsers() { return repo.findAll(); }

    public User getUserById(Long id) { return repo.findById(id).orElse(null); }

    public User updateUser(Long id, User user) {
        user.setId(id);
        return repo.save(user);
    }

    public void deleteUser(Long id) { repo.deleteById(id); }

    public List<User> getUsersByRole(String role) {
        return repo.findByRole(role);
    }

    public Page<User> getUsersPaginated(int page, int size) {
        return repo.findAll(PageRequest.of(page, size));
    }
}
