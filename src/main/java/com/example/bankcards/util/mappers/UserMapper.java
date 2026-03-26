package com.example.bankcards.util.mappers;

import com.example.bankcards.dto.user.UserDto;
import com.example.bankcards.dto.user.UserUpdateDto;
import com.example.bankcards.entity.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import static org.mapstruct.NullValuePropertyMappingStrategy.IGNORE;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toUserDto(User user);
    User fromUserUpdateDto(UserUpdateDto userUpdateDto);

    @BeanMapping(nullValuePropertyMappingStrategy = IGNORE)
    @Mapping(target = "authorities", ignore = true)
    User merge(@MappingTarget User target, User source);
}
