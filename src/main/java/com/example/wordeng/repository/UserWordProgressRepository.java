package com.example.wordeng.repository;

import com.example.wordeng.model.UserWordProgress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserWordProgressRepository extends JpaRepository<UserWordProgress, UUID> {
}
