package com.example.wordeng.web.controller;

import com.example.wordeng.mapper.WordMapper;
import com.example.wordeng.service.WordService;
import com.example.wordeng.web.model.word.UpsertWordRequest;
import com.example.wordeng.web.model.word.WordFilter;
import com.example.wordeng.web.model.word.WordListResponse;
import com.example.wordeng.web.model.word.WordResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/words")
@RequiredArgsConstructor
public class WordController {

    private final WordService wordService;

    private final WordMapper wordMapper;

    @GetMapping
    public ResponseEntity<WordListResponse> getAll(@RequestBody @Valid WordFilter wordFilter) {
        return ResponseEntity.ok(wordMapper.wordListToWordListResponse(wordService.getAll(wordFilter)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<WordResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(wordMapper.wordToResponse(wordService.getById(id)));
    }

    @GetMapping("/by-tags")
    public ResponseEntity<WordListResponse> getByTags(@RequestBody @Valid WordFilter wordFilter) {
        return ResponseEntity.ok(wordMapper.wordListToWordListResponse(wordService.getAllByTags(wordFilter)));
    }

    @GetMapping("/by-translation")
    public ResponseEntity<WordListResponse> getByTranslation(@RequestBody @Valid WordFilter wordFilter) {
        return ResponseEntity.ok(wordMapper.wordListToWordListResponse(wordService.getAllByTranslation(wordFilter)));
    }

    @GetMapping("/by-part-of-speech")
    public ResponseEntity<WordListResponse> getByPartOfSpeech(@RequestBody @Valid WordFilter wordFilter) {
        return ResponseEntity.ok(wordMapper.wordListToWordListResponse(wordService.getAllByPartOfSpeech(wordFilter)));
    }

    @GetMapping("/by-text")
    public ResponseEntity<WordListResponse> getByText(@RequestBody @Valid WordFilter wordFilter) {
        return ResponseEntity.ok(wordMapper.wordListToWordListResponse(wordService.getByText(wordFilter)));
    }

    @PostMapping
    public ResponseEntity<WordResponse> create(@RequestBody @Valid UpsertWordRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(wordMapper.wordToResponse(wordService.create(wordMapper.requestToWord(request))));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WordResponse> update(@PathVariable UUID id, @RequestBody @Valid UpsertWordRequest request) {
        return ResponseEntity.ok(wordMapper.wordToResponse(wordService.update(wordMapper.requestToWord(id, request))));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable UUID id) {
        wordService.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
