package com.example.wordeng.repository.specification;

import com.example.wordeng.model.Word;
import com.example.wordeng.model.enums.PartOfSpeech;
import com.example.wordeng.web.model.word.WordFilter;
import jakarta.persistence.criteria.Join;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public interface WordSpecification {

    static Specification<Word> withFilter(WordFilter wordFilter) {
        return Specification.allOf(byTags(wordFilter.getTags())
                .and(byTranslation(wordFilter.getTranslations()))
                .and(byPartOfSpeech(wordFilter.getPartOfSpeech()))
                .and(byText(wordFilter.getText())));
    }

    static Specification<Word> byTags(List<String> tags) {
        return (root, query, criteriaBuilder) -> {
            if (tags == null || tags.isEmpty()) return null;

            List<String> lowerTags = tags.stream().map(String::toLowerCase).toList();

            query.distinct(true);

            Join<Word, String> join = root.join("tags");

            return join.in(lowerTags);
        };
    }

    static Specification<Word> byTranslation(List<String> translations) {
        return (root, query, criteriaBuilder) -> {
            if (translations == null || translations.isEmpty()) return null;

            List<String> lowerTranslations = translations.stream().map(String::toLowerCase).toList();

            query.distinct(true);

            Join<Word, String> join = root.join("translations");

            return join.in(lowerTranslations);
        };
    }

    static Specification<Word> byPartOfSpeech(String partOfSpeech) {
        return (root, query, criteriaBuilder) -> {
            if (partOfSpeech == null) return null;

            return criteriaBuilder.equal(root.get("partOfSpeech"), PartOfSpeech.valueOf(partOfSpeech.toUpperCase()));
        };
    }


    static Specification<Word> byText(String text) {
        return (root, query, criteriaBuilder) -> {
            if (text == null || text.isEmpty()) return null;

            return criteriaBuilder.like(criteriaBuilder.lower(root.get("text")), "%" + text.toLowerCase() + "%");
        };
    }

}
