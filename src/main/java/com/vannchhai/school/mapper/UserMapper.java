package com.vannchhai.school.mapper;


import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.vannchhai.school.dto.AddUserRequest;
import com.vannchhai.school.dto.UserResponse;
import com.vannchhai.school.model.User;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    UserResponse toUserResponse(User user);

    @Mapping(target = "id", ignore = true)
    User toUser(AddUserRequest request);
}