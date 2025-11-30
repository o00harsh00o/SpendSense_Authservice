package com.spendsense.authservice.mappers;

import org.mapstruct.Mapper;

import com.spendsense.authservice.dto.UserRequestDto;
import com.spendsense.authservice.dto.UserResponseDto;
import com.spendsense.authservice.entity.UserEntity;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserEntity toEntity(UserRequestDto dto);

    UserResponseDto toResponse(UserEntity entity);
}