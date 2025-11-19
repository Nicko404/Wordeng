package com.example.wordeng.web.model.word;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WordResponse {

    private UUID id;

    private String text;

    private String transcription;

    @Builder.Default
    private List<String> translations = new ArrayList<>();

    @Builder.Default
    private List<String> examples = new ArrayList<>();

    private String partOfSpeech;

    private String difficulty;

    private UUID createdBy;

    @Builder.Default
    private List<String> tags = new ArrayList<>();

    private LocalDateTime updatedAt;
}
