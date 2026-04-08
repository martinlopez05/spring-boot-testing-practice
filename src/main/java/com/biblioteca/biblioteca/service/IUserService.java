package com.biblioteca.biblioteca.service;

import com.biblioteca.biblioteca.dto.UserRequestDTO;
import com.biblioteca.biblioteca.dto.UserResponseDTO;

import java.util.List;

public interface IUserService {

    UserResponseDTO create(UserRequestDTO userRequestDTO);
    UserResponseDTO findById(Long id);
    List<UserResponseDTO> findAll();
    void delete(Long id);
    UserResponseDTO edit(Long id, UserRequestDTO UserRequest);
}
