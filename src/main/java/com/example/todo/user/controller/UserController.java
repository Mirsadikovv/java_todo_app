package com.example.todo.user.controller;

import org.springdoc.core.converters.models.PageableAsQueryParam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo.user.dto.UserDto;
import com.example.todo.user.model.User;
import com.example.todo.user.service.UserService;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "User")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/")
    public User createUser(@RequestBody UserDto.CreateUserDTO user) {
        return userService.createUser(user);
    }

    @PageableAsQueryParam
    @GetMapping("/")
    public Page<User> getUsersByName(
            @Parameter(hidden = true) @PageableDefault(size = 10, page = 0) Pageable pageable) {
        return userService.getAllUsers(pageable);
    }

    @PatchMapping("/")
    public User updateUser(@RequestParam Long id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    @DeleteMapping("/")
    public void deleteUser(Long id) {
        userService.deleteUser(id);
    }

}
