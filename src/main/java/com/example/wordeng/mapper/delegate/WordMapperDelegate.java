package com.example.wordeng.mapper.delegate;

import com.example.wordeng.mapper.WordMapper;
import com.example.wordeng.model.Word;
import com.example.wordeng.model.enums.Difficulty;
import com.example.wordeng.model.enums.PartOfSpeech;
import com.example.wordeng.service.UserService;
import com.example.wordeng.web.model.word.UpsertWordRequest;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Data
public abstract class WordMapperDelegate implements WordMapper {

    @Autowired
    private UserService userService;

    @Override
    public Word requestToWord(UpsertWordRequest request) {
        return Word.builder()
                .text(request.getText())
                .transcription(request.getTranscription())
                .translations(request.getTranslations())
                .examples(request.getExamples())
                .partOfSpeech(PartOfSpeech.valueOf(request.getPartOfSpeech().toUpperCase()))
                .difficulty(Difficulty.valueOf(request.getDifficulty()))
                .createdBy(userService.getById(request.getCreatedById()))
                .tags(request.getTags())
                .build();
    }
}
