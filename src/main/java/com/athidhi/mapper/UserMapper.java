package com.athidhi.mapper;

import com.athidhi.entity.User;
import com.athidhi.model.UserRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(UserRequest userRequest);
    UserRequest toEntity(User user);
}
