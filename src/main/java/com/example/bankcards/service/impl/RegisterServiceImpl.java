package com.example.bankcards.service.impl;

import com.example.bankcards.dto.user.RegisterForm;
import com.example.bankcards.entity.User;
import com.example.bankcards.exception.UserFoundException;
import com.example.bankcards.repository.UserRepository;
import com.example.bankcards.service.RegisterService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RegisterServiceImpl implements RegisterService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    @Override
    public void register(RegisterForm registerForm) {
        User user = User.builder()
                .firstName(registerForm.getFirstName())
                .lastName(registerForm.getLastName())
                .email(registerForm.getEmail())
                .password(passwordEncoder.encode(registerForm.getPassword()))
                .createdAt(new Date())
                .role(User.Role.USER)
                .state(User.State.NOT_CONFIRMED)
                .confirmUUID(UUID.randomUUID().toString())
                .build();
        if (userRepository.findByEmail(registerForm.getEmail()).isEmpty()) {
            userRepository.save(user);
        } else {
            throw new UserFoundException(registerForm.getEmail());
        }
    }
}
