package com.example.wordeng.service;

import com.example.wordeng.repository.UserWordProgressRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserWordProgressService {

    private final UserWordProgressRepository wordProgressRepository;
}
