package com.cat.user_service.controller;

import com.cat.user_service.dto.UserRegistrationRequest;
import com.cat.user_service.dto.UserResponse;
import com.cat.user_service.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserResponse> registerUser(
            @RequestHeader(value = "X-API-Version", defaultValue = "1") String apiVersion,
            @Valid @RequestBody UserRegistrationRequest request) {
        
        UserResponse response = userService.registerUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
