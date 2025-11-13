package com.example.wordeng.repository;

import com.example.wordeng.model.WordList;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WordListRepository extends JpaRepository<WordList, UUID> {
}
