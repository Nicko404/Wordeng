package com.example.wordeng.web.model.word;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpsertWordRequest {

    @NotBlank(message = "Text must not be empty.")
    @Size(max = 255, message = "Text must be at most {max} characters long.")
    private String text;

    @Size(max = 255, message = "Transcription must be at most {max} characters long.")
    private String transcription;

    @NotEmpty(message = "At least one translation is required.")
    private List<
            @NotBlank(message = "Translation must not be empty.")
            @Size(max = 255, message = "Translation must be at most 255 characters long.")
                    String> translations;

    @NotEmpty(message = "At least one example is required.")
    private List<
            @NotBlank(message = "Example must not be empty.")
            @Size(max = 500, message = "Example must be at most 500 characters long.")
                    String> examples;

    @NotNull(message = "Part of speech is required.")
    @Pattern(regexp = "NOUN|PRONOUN|ADJECTIVE|VERB|ADVERB|PREPOSITION|CONJUNCTION|INTERJECTION|" +
            "noun|pronoun|adjective|verb|adverb|preposition|conjuction|interjection")
    private String partOfSpeech;

    @NotNull(message = "Difficulty is required.")
    @Pattern(regexp = "EASY|MEDIUM|HARD|easy|medium|hard")
    private String difficulty;

    @NotNull(message = "createdById is required.")
    private UUID createdById;

    @NotNull(message = "Tags is required.")
    private List<
            @NotBlank(message = "Tag must not be empty.")
            @Size(max = 50, message = "Tag must be at most 50 characters long.")
                    String> tags;
}
