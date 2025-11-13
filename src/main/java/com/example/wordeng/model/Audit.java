package com.example.wordeng.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Audit {

    private UUID id;

    private UUID userId;

    private String action;

    private String metadata;

    private LocalDateTime createdAt;
}
