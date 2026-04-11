package com.biblioteca.biblioteca.controller;


import com.biblioteca.biblioteca.dto.UserRequestDTO;
import com.biblioteca.biblioteca.dto.UserResponseDTO;
import com.biblioteca.biblioteca.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import org.hibernate.action.internal.EntityActionVetoException;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void create_shouldReturn201_whenRequestIsValid() throws Exception {
        UserRequestDTO requestDTO = UserRequestDTO.builder().name("Martin").email("martinlopez45630@gmail.com").build();

        UserResponseDTO responseDTO = UserResponseDTO.builder().id(1L).name("Martin").email("martinlopez45630@gmail.com").build();

        when(userService.create(any(UserRequestDTO.class))).thenReturn(responseDTO);


        mockMvc.perform(MockMvcRequestBuilders.post("/user")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.email").value("martinlopez45630@gmail.com"));
    }

    @Nested
    class getUserById {
        @Test
        void shouldReturn200_whenUserExists() throws Exception {
            Long idExist = 1L;
            UserResponseDTO userResponse = UserResponseDTO.builder().id(idExist).name("Martin").email("martinlopez45630@gmail.com").age(22).build();

            when(userService.findById(any(Long.class))).thenReturn(userResponse);

            mockMvc.perform(MockMvcRequestBuilders.get("/user/" + idExist)
                            .accept(MediaType.APPLICATION_JSON))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(1L))
                    .andExpect(jsonPath("$.name").value("Martin"))
                    .andExpect(jsonPath("$.age").value(22))
                    .andExpect(jsonPath("$.email").value("martinlopez45630@gmail.com"));

        }

        @Test
        void shouldReturn404_whenUserDoesNotExist() throws Exception {
            Long idNotExists = 99L;

            when(userService.findById(any(Long.class))).thenThrow(EntityNotFoundException.class);

            mockMvc.perform(MockMvcRequestBuilders.get("/user/" + idNotExists))
                    .andExpect(status().isNotFound());

            verify(userService,times(1)).findById(idNotExists);
        }
    }




    @Test
    void getAllusers_shouldReturn200_whenUsersExists() throws Exception {

        UserResponseDTO userResponse1 = UserResponseDTO.builder().id(1L).name("Martin").email("martinlopez45630@gmail.com").age(22).build();
        UserResponseDTO userResponse2 = UserResponseDTO.builder().id(2L).name("Juan").email("mellijuan2004@gmail.com").age(22).build();

        when(userService.findAll()).thenReturn(List.of(userResponse1,userResponse2));

        mockMvc.perform(MockMvcRequestBuilders.get("/user")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.size()").value(2)) // Fundamental: validamos que vengan exactamente 2 usuarios

                // Verificamos el primer elemento (Posición 0)
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].name").value("Martin"))

                // Verificamos el segundo elemento (Posición 1)
                .andExpect(jsonPath("$[1].id").value(2L))
                .andExpect(jsonPath("$[1].name").value("Juan"));

    }


    @Test
    void delete_shouldreturn204_whenUserIdIsValid() throws Exception {

        Long idExist = 1L;

        mockMvc.perform(MockMvcRequestBuilders.delete("/user/" + idExist))
                .andExpect(status().isNoContent());

        verify(userService, times(1)).delete(idExist);
    }


    @Test
    void edit_shouldreturn200_whenUserEdited() throws Exception {

        UserRequestDTO requestDTO = UserRequestDTO.builder()
                .name("martin")
                .age(22)
                .email("martinlopez45630@gmail.com")
                .build();

        Long idExist = 1L;

        UserResponseDTO userResponseDTO = UserResponseDTO.builder()
                .id(1L)
                .name("martin")
                .age(22)
                .email("martinlopez45630@gmail.com")
                .build();

        when(userService.edit(any(Long.class),any(UserRequestDTO.class))).thenReturn(userResponseDTO);

        mockMvc.perform(MockMvcRequestBuilders.put("/user/" + idExist)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(idExist))
                .andExpect(jsonPath("$.email").value("martinlopez45630@gmail.com"))
                .andExpect(jsonPath("$.name").value("martin"))
                .andExpect(jsonPath("$.age").value(22));

        verify(userService,times(1)).edit(idExist,requestDTO);
    }



}
