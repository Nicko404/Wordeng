package com.example.wordeng.mapper;

import com.example.wordeng.mapper.delegate.WordMapperDelegate;
import com.example.wordeng.model.Word;
import com.example.wordeng.web.model.word.UpsertWordRequest;
import com.example.wordeng.web.model.word.WordListResponse;
import com.example.wordeng.web.model.word.WordResponse;
import org.mapstruct.DecoratedWith;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

import java.util.List;
import java.util.UUID;

@DecoratedWith(WordMapperDelegate.class)
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface WordMapper {

    Word requestToWord(UpsertWordRequest request);

    default Word requestToWord(UUID id, UpsertWordRequest request) {
        var word = requestToWord(request);
        word.setId(id);

        return word;
    }

    @Mapping(source = "createdBy.id", target = "createdBy")
    WordResponse wordToResponse(Word word);

    default WordListResponse wordListToWordListResponse(List<Word> words) {
        return new WordListResponse(words.stream().map(this::wordToResponse).toList());
    }
}
