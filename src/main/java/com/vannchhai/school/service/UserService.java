package com.vannchhai.school.service;

import java.util.List;

import com.vannchhai.school.dto.AddUserRequest;
import com.vannchhai.school.dto.UpdateUserRequest;
import com.vannchhai.school.dto.UserResponse;


public interface UserService  {
    List<UserResponse> getUser();
    UserResponse addUser(AddUserRequest request);
    UserResponse getUserDetail(Long id);
    UserResponse updateUser(Long id, UpdateUserRequest request);
    void deleteUser(Long id);
}
