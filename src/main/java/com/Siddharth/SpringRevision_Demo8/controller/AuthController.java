package com.Siddharth.SpringRevision_Demo8.controller;

import com.Siddharth.SpringRevision_Demo8.dto.SignupRequest;
import com.Siddharth.SpringRevision_Demo8.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<Map<String, String>> registerUser(
            @Valid @RequestBody SignupRequest signupRequest) {
        authService.registerUser(signupRequest);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of(
                        "message" , "User registered successfully"
                ));
    }
}
