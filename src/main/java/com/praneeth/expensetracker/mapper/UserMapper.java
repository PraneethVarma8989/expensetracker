package com.praneeth.expensetracker.mapper;

import com.praneeth.expensetracker.dto.UserDto;
import com.praneeth.expensetracker.entity.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(UserDto userDto);
    UserDto toDto(User user);
}
