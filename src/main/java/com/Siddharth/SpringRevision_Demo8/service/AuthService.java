package com.Siddharth.SpringRevision_Demo8.service;

import com.Siddharth.SpringRevision_Demo8.dto.SignupRequest;
import com.Siddharth.SpringRevision_Demo8.entity.User;
import com.Siddharth.SpringRevision_Demo8.exception.UserAlreadyExistsException;
import com.Siddharth.SpringRevision_Demo8.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void registerUser(SignupRequest signupRequest) {
        if (userRepository.existsByUsername(signupRequest.username)) {
            throw new UserAlreadyExistsException("Username already exists");
        }
        if (userRepository.existsByEmail(signupRequest.email)) {
            throw new UserAlreadyExistsException("Email already exists");
        }
        User user = new User();

        user.setUsername(signupRequest.username);
        user.setEmail(signupRequest.email);

        user.setPassword(
                passwordEncoder.encode(signupRequest.password)
        );

        user.setRole("USER");

        userRepository.save(user);

    }

}
