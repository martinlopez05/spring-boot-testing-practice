package com.biblioteca.biblioteca.mapper;

import com.biblioteca.biblioteca.dto.UserRequestDTO;
import com.biblioteca.biblioteca.dto.UserResponseDTO;
import com.biblioteca.biblioteca.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IUserMapper {
    IUserMapper INSTANCE = Mappers.getMapper(IUserMapper.class);

    UserResponseDTO toUserResponse(User user);

    @Mapping(source = "name", target = "name")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "age", target = "age")
    User toEntity(UserRequestDTO userRequestDTO);

    void updateEntityFromDto(UserRequestDTO dto, @MappingTarget User entity);

    List<UserResponseDTO> toResponseList(List<User> users);
}
