package com.vannchhai.school.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.vannchhai.school.dto.AddUserRequest;
import com.vannchhai.school.dto.UpdateUserRequest;
import com.vannchhai.school.dto.UserResponse;
import com.vannchhai.school.exception.ResourceNotFoundException;
import com.vannchhai.school.mapper.UserMapper;
// import com.vannchhai.school.mapper.UserMapperImpl;
import com.vannchhai.school.model.User;
import com.vannchhai.school.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;

    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public UserResponse addUser(AddUserRequest request) {
        User user = userMapper.toUser(request);
        return userMapper.toUserResponse(userRepository.save(user));
    }

    public Optional<User> update(Long id, String name, String email, String password) {
        return userRepository.findById(id).map(user -> {
            user.setName(name);
            user.setEmail(email);
            user.setPassword(password);
            return user;
        });
    }

    @Override
    public List<UserResponse> getUser() {
        return userRepository.findAll().stream().map(u -> userMapper.toUserResponse(u)).toList();
    }

    @Override
    public UserResponse getUserDetail(Long id) {  
        User userModel = userRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException(
                            "User", "id", id));

        return userMapper.toUserResponse(userModel);
    }

    @Override
    public UserResponse updateUser(Long id, UpdateUserRequest request) {
        User userModel = userRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundException(
                            "User", "id", id));

        userModel.setName(request.getName());
        
        User savUser = userRepository.save(userModel);
        return userMapper.toUserResponse(savUser);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
} 
