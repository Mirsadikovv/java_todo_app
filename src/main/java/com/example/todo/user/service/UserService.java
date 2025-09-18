package com.example.todo.user.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.todo.user.dto.UserDto;
import com.example.todo.user.model.User;
import com.example.todo.user.repository.UserRepository;

import jakarta.persistence.EntityManager;

@Service
public class UserService {

    // private final EntityManager entityManager;

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository, EntityManager entityManager) {
        // this.entityManager = entityManager;
        this.userRepository = userRepository;
    }

    public User createUser(UserDto.CreateUserDTO in) {

        final var user = new User();
        user.setName(in.getName());

        return userRepository.save(user);
    }

    public Page<User> getAllUsers(Pageable pageable) {
        // var users = entityManager.createQuery("SELECT u FROM User u WHERE u.name LIKE
        // %'?'%").unwrap(User.class);
        return userRepository.findAll(pageable);
    }

    public User updateUser(Long id, User user) {
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
