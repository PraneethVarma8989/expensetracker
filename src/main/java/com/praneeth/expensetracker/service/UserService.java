package com.praneeth.expensetracker.service;

import com.praneeth.expensetracker.dto.UserDto;
import com.praneeth.expensetracker.entity.User;
import com.praneeth.expensetracker.mapper.UserMapper;
import com.praneeth.expensetracker.repo.UserRepo;
import com.praneeth.expensetracker.security.JwtUtil;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final UserRepo repo;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;

    public UserService(UserRepo repo, PasswordEncoder passwordEncoder, UserMapper userMapper, JwtUtil jwtUtil, UserDetailsService userDetailsService) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
        this.userMapper = userMapper;
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    public ResponseEntity<?> registerUser(User user) {
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(encodedPassword);
        User savedUser = repo.save(user);
        return ResponseEntity.status(HttpStatusCode.valueOf(201)).body(savedUser);
    }

    public ResponseEntity<?> getAllUsers() {
        List<User> users = repo.findAll();
        List<UserDto> userDtos = new ArrayList<>();
        for (User user : users) {
            userDtos.add(userMapper.toDto(user));
        }
        return ResponseEntity.status(HttpStatusCode.valueOf(200)).body(userDtos);
    }

    public String generateJWT(UserDto user) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUserName());
        if(userDetails != null && passwordEncoder.matches(user.getPassword(), userDetails.getPassword())){
            return jwtUtil.generateJwt(user.getUserName());
        }
        return "incorrect credentials";
    }
}
