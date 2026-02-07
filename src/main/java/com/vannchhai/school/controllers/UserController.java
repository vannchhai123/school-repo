package com.vannchhai.school.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vannchhai.school.dto.AddUserRequest;
import com.vannchhai.school.dto.UpdateUserRequest;
import com.vannchhai.school.dto.UserResponse;
import com.vannchhai.school.service.UserService;

@RestController
@RequestMapping(UserController.ROOT_URL)
public class UserController {

    public static final String ROOT_URL = "/v1/api/users";

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponse> getAllUsers() {
        return userService.getUser();
    }

    @PostMapping()
    public UserResponse addUser(@RequestBody AddUserRequest request) {
        return userService.addUser(request);
    }

    @GetMapping("/{id}")
    public UserResponse getUserDetail(@PathVariable Long id){
        return userService.getUserDetail(id);
    }

    @PatchMapping("/{id}")
    public UserResponse updateUser(@PathVariable Long id, @RequestBody UpdateUserRequest request) {
        return userService.updateUser(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
