package com.example.wordeng.repository;

import com.example.wordeng.model.Word;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WordRepository extends JpaRepository<Word, UUID> {
}
