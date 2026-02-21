package com.workflowx.controller;

import com.workflowx.dto.LoginRequest;
import com.workflowx.dto.LoginResponse;
import com.workflowx.dto.RegisterRequest;
import com.workflowx.entity.User;
import com.workflowx.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> register(@Valid @RequestBody RegisterRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.registerUser(request));
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest loginRequest){
        String token = userService.loginUser(
                loginRequest.getEmail(),
                loginRequest.getPassword());
        return new LoginResponse(token);
    }

}
