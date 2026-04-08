package com.biblioteca.biblioteca.service;

import com.biblioteca.biblioteca.dto.UserRequestDTO;
import com.biblioteca.biblioteca.dto.UserResponseDTO;
import com.biblioteca.biblioteca.mapper.IUserMapper;
import com.biblioteca.biblioteca.model.User;
import com.biblioteca.biblioteca.repository.IUserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService{


    @Autowired
    IUserRepository userRepository;

    @Autowired
    IUserMapper userMapper;

    @Override
    public UserResponseDTO create(UserRequestDTO userRequestDTO) {
        User user = userMapper.toEntity(userRequestDTO);
        User userCreated = userRepository.save(user);

        return userMapper.toUserResponse(userCreated);

    }

    @Override
    public UserResponseDTO findById(Long id) {
        return userMapper.toUserResponse(userRepository.findById(id).orElseThrow(EntityNotFoundException::new));
    }

    @Override
    public List<UserResponseDTO> findAll() {
        return userMapper.toResponseList(userRepository.findAll());
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public UserResponseDTO edit(Long id, UserRequestDTO userRequest) {
        User userEdited = userRepository.findById(id).orElseThrow(EntityNotFoundException::new);

        userMapper.updateEntityFromDto(userRequest, userEdited);

        User userSaved = userRepository.save(userEdited);

        return userMapper.toUserResponse(userSaved);

    }
}
