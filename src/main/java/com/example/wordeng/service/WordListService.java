package com.example.wordeng.service;

import com.example.wordeng.repository.WordListRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WordListService {

    private final WordListRepository wordListRepository;
}
