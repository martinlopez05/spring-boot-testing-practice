package com.biblioteca.biblioteca.service;


import com.biblioteca.biblioteca.dto.UserRequestDTO;
import com.biblioteca.biblioteca.dto.UserResponseDTO;
import com.biblioteca.biblioteca.mapper.IUserMapper;
import com.biblioteca.biblioteca.model.User;
import com.biblioteca.biblioteca.repository.IUserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    IUserRepository userRepository;

    @Mock
    IUserMapper userMapper;

    @InjectMocks
    UserService userService;

    @Test
    void create_shouldReturnUserResponse_whenDataIsValid(){
        //given
        UserRequestDTO request = UserRequestDTO.builder().age(24).name("Martin").email("martin@gmail.com").build();

        User userEntity = new User();
        User savedEntity = new User();

        UserResponseDTO expectedDTO = UserResponseDTO.builder().age(24).name("Martin").email("martin@gmail.com").build();

        when(userMapper.toEntity(any(UserRequestDTO.class))).thenReturn(userEntity);
        when(userRepository.save(any(User.class))).thenReturn(savedEntity);
        when(userMapper.toUserResponse(any(User.class))).thenReturn(expectedDTO);

        //when
        UserResponseDTO result = userService.create(request);

        //then
        Assertions.assertNotNull(result);
        Assertions.assertEquals("Martin", result.getName());
        Assertions.assertEquals(24, result.getAge());

        verify(userRepository, Mockito.times(1)).save(any(User.class));
    }


    @Test
    void findById_shouldReturnUserResponse_whenIdExists(){

        Long idExists = 1L;

        UserResponseDTO userResponseDTO = UserResponseDTO.builder()
                .id(1L)
                .age(17)
                .name("Juan Pablo López")
                .email("mellijuan2004@gmail.com")
                .build();

        User userEntity = User.builder().id(1L)
                .age(17)
                .name("Juan Pablo López")
                .email("mellijuan2004@gmail.com")
                .build();

        when(userRepository.findById(any(Long.class))).thenReturn(Optional.of(userEntity));

        when(userMapper.toUserResponse(any(User.class))).thenReturn(userResponseDTO);

        UserResponseDTO result = userService.findById(idExists);

        Assertions.assertNotNull(result);
        Assertions.assertEquals(userResponseDTO.getAge(),result.getAge());
        Assertions.assertEquals(userResponseDTO.getId(),result.getId());
        Assertions.assertEquals(userResponseDTO.getName(),result.getName());
        Assertions.assertEquals(userResponseDTO.getEmail(),result.getEmail());

        verify(userRepository, Mockito.times(1)).findById(any(Long.class));

    }


    @Test
    void findAll_shouldReturnUserList_whenUsersExist(){

        User userFirst = User.builder().id(1L).name("martin").build();
        User userSecond = User.builder().id(2L).name("juan").build();

        List<User> users = List.of(userFirst,userSecond);

        UserResponseDTO userResponseFirst = UserResponseDTO.builder().id(1L).name("martin").build();
        UserResponseDTO userResponseSecond = UserResponseDTO.builder().id(2L).name("juan").build();

        List<UserResponseDTO> usersResponse = List.of(userResponseFirst,userResponseSecond);

        when(userRepository.findAll()).thenReturn(users);
        when(userMapper.toResponseList(users)).thenReturn(usersResponse);

        List<UserResponseDTO> result = userService.findAll();

        Assertions.assertEquals(usersResponse.size(),result.size());
        Assertions.assertEquals(usersResponse.get(0).getId(),result.get(0).getId());
        Assertions.assertEquals(usersResponse.get(1).getId(),result.get(1).getId());

        verify(userRepository).findAll();
        verify(userMapper).toResponseList(users);

    }

    @Test
    void edit_shouldUpdateAndReturnUser_whenUserExists() {
        Long userId = 1L;
        User userFind = User.builder().id(userId).name("martin").age(17).build();
        User userEdited = User.builder().id(userId).name("juan").age(25).email("mellijuan2004@gmail.com").build();
        UserRequestDTO userRequestDTO = UserRequestDTO.builder().name("juan").email("mellijuan2004@gmail.com").build();
        UserResponseDTO userResponseDTO = UserResponseDTO.builder().id(userId).age(25).name("juan").id(1L).email("mellijuan2004@gmail.com").build();

        when(userRepository.findById(any(Long.class))).thenReturn(Optional.of(userFind));
        when(userRepository.save(any(User.class))).thenReturn(userEdited);
        when(userMapper.toUserResponse(any(User.class))).thenReturn(userResponseDTO);

        UserResponseDTO result = userService.edit(userFind.getId(),userRequestDTO);

        Assertions.assertEquals(userEdited.getId(),result.getId());
        Assertions.assertEquals(userEdited.getName(),result.getName());
        Assertions.assertEquals(userEdited.getAge(),result.getAge());
        Assertions.assertEquals(userEdited.getEmail(),result.getEmail());

        verify(userRepository).findById(userId);
        verify(userRepository).save(userFind);
        verify(userMapper).updateEntityFromDto(userRequestDTO,userFind);
        verify(userMapper).toUserResponse(userEdited);
    }

    @Test
    void delete_shouldDeleteUser_whenUserExist(){
        Long userId = 1L;

        userService.delete(1L);

        verify(userRepository).deleteById(userId);

    }

    @Test
    void findById_shouldThrowEntityNotFoundException_whenUserDoesNotExist(){

        Long idNotExists = 99L;

        when(userRepository.findById(idNotExists)).thenReturn(Optional.empty());

        Assertions.assertThrows(EntityNotFoundException.class,() ->{
            userService.findById(idNotExists);
        });

        verify(userMapper,never()).toUserResponse(any(User.class));

    }


    @Test
    void findAll_shouldReturnEmptyList_whenNoUsersExist() {

        when(userRepository.findAll()).thenReturn(List.of());


        when(userMapper.toResponseList(anyList())).thenReturn(List.of());


        List<UserResponseDTO> result = userService.findAll();


        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.isEmpty());
        Assertions.assertEquals(0, result.size());

        verify(userRepository).findAll();
        verify(userMapper).toResponseList(anyList());
    }


    @Test
    void edit_shouldThrowEntityNotFoundException_whenUserDoesNotExist(){
        Long idNotExists = 99L;

        when(userRepository.findById(idNotExists)).thenReturn(Optional.empty());

        Assertions.assertThrows(EntityNotFoundException.class,() ->{
            userService.edit(idNotExists, new UserRequestDTO());
        });

        verify(userMapper,never()).toUserResponse(any(User.class));
        verify(userRepository, never()).save(any(User.class));
    }


}
