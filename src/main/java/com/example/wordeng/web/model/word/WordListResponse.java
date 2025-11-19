package com.example.wordeng.web.model.word;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WordListResponse {

    @Builder.Default
    private List<WordResponse> words = new ArrayList<>();
}
