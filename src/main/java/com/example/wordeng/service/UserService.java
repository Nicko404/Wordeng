package com.example.wordeng.service;

import com.example.wordeng.exception.EntityNotFoundException;
import com.example.wordeng.model.User;
import com.example.wordeng.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public Boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    public Boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    public User getById(UUID id) {
        return userRepository.findById(id).orElseThrow(() ->
                new EntityNotFoundException(
                        MessageFormat.format("User with ID {0} not found!", id)
                ));
    }
}
