package com.example.wordeng.service;

import com.example.wordeng.exception.EntityNotFoundException;
import com.example.wordeng.model.Word;
import com.example.wordeng.repository.WordRepository;
import com.example.wordeng.repository.specification.WordSpecification;
import com.example.wordeng.utils.BeanUtils;
import com.example.wordeng.web.model.word.WordFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WordService {

    private final WordRepository wordRepository;

    public List<Word> getAll(WordFilter wordFilter) {
        return wordRepository.findAll(
                WordSpecification.withFilter(wordFilter),
                PageRequest.of(wordFilter.getPageNumber(), wordFilter.getPageSize())
        ).getContent();
    }

    public List<Word> getAllByTags(WordFilter wordFilter) {
        return wordRepository.findAll(
                WordSpecification.byTags(wordFilter.getTags()),
                PageRequest.of(wordFilter.getPageNumber(), wordFilter.getPageSize())
        ).getContent();
    }

    public List<Word> getAllByTranslation(WordFilter wordFilter) {
        return wordRepository.findAll(
                WordSpecification.byTranslation(wordFilter.getTranslations()),
                PageRequest.of(wordFilter.getPageNumber(), wordFilter.getPageSize())
        ).getContent();
    }

    public List<Word> getAllByPartOfSpeech(WordFilter wordFilter) {
        return wordRepository.findAll(
                WordSpecification.byPartOfSpeech(wordFilter.getPartOfSpeech()),
                PageRequest.of(wordFilter.getPageNumber(), wordFilter.getPageSize())
        ).getContent();
    }

    public List<Word> getByText(WordFilter wordFilter) {
        return wordRepository.findAll(
                WordSpecification.byText(wordFilter.getText()),
                PageRequest.of(wordFilter.getPageNumber(), wordFilter.getPageSize())
        ).getContent();
    }

    public Word getById(UUID id) {
        return wordRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                MessageFormat.format("Word with ID {0} not found!", id)
        ));
    }

    public Word create(Word word) {
        word.setTags(collectionToLowerCase(word.getTags()));
        word.setTranslations(collectionToLowerCase(word.getTranslations()));
        word.setText(word.getText().toLowerCase());

        return wordRepository.save(word);
    }

    public Word update(Word word) {
        Word existedWord = getById(word.getId());

        BeanUtils.copyNonNullProperties(word, existedWord);

        return wordRepository.save(existedWord);
    }

    public void deleteById(UUID id) {
        wordRepository.deleteById(id);
    }

    private List<String> collectionToLowerCase(Collection<String> collection) {
        return collection.stream().map(String::toLowerCase).toList();
    }


}
