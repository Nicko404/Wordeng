package com.example.wordeng.web.model.word;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WordFilter {

    private List<
            @NotBlank(message = "Tag must not be empty.")
            @Size(max = 50, message = "Tag must be at most {max} characters long.")
                    String> tags;

    private List<
            @NotBlank(message = "Translation must not be empty.")
            @Size(max = 255, message = "Translation must be at most 255 characters long.")
                    String> translations;

    private String partOfSpeech;

    @Size(max = 255, message = "Text must be at most 255 characters long.")
    private String text;

    @NotNull(message = "Page number is required.")
    private Integer pageNumber;

    @NotNull(message = "Page size is required.")
    @Min(value = 1, message = "Page size must be at least 1.")
    private Integer pageSize;
}
