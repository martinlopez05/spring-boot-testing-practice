package com.biblioteca.biblioteca.controller;

import com.biblioteca.biblioteca.dto.UserRequestDTO;
import com.biblioteca.biblioteca.dto.UserResponseDTO;
import com.biblioteca.biblioteca.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    IUserService userService;


    @GetMapping("/{userId}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long userId){
        UserResponseDTO userResponseDTO = userService.findById(userId);
        return ResponseEntity.ok(userResponseDTO);
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.findAll());
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> create(@RequestBody UserRequestDTO userRequestDTO){
        UserResponseDTO userResponseDTO = userService.create(userRequestDTO);
        return new ResponseEntity<>(userResponseDTO,HttpStatus.CREATED);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<?> delete(@PathVariable Long userId){
        userService.delete(userId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserResponseDTO> editUser(@PathVariable Long userId,@RequestBody UserRequestDTO userRequestDTO){
        UserResponseDTO userEdited = userService.edit(userId,userRequestDTO);
        return ResponseEntity.ok(userEdited);
    }

}
