package com.praneeth.expensetracker.controller;

import com.praneeth.expensetracker.dto.UserDto;
import com.praneeth.expensetracker.mapper.UserMapper;
import com.praneeth.expensetracker.security.JwtUtil;
import com.praneeth.expensetracker.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.web.servlet.function.ServerResponse.status;

@RestController
@RequestMapping("/api")
public class UserController {
    private final UserService userService;
    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;

    public UserController(UserService userService, UserMapper userMapper, AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.userService = userService;
        this.userMapper = userMapper;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/auth/users")
    public ResponseEntity<?> registerUser(HttpServletRequest httpServletRequest, @RequestBody UserDto userDto) {
        return userService.registerUser(userMapper.toEntity(userDto));
    }

    @GetMapping("/testconnection/{name}")
    public ResponseEntity<?> testConnection(@PathVariable String name) {
        return ResponseEntity.status(HttpStatus.OK).body("Hi " + name + "!!!. Successfully connected ..");
    }

    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> getBearerToken(@RequestBody UserDto user) {
        String jwtToken = userService.generateJWT(user);
        return ResponseEntity.status(HttpStatus.OK).body(jwtToken);
    }
}