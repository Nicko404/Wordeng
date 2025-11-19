package com.example.wordeng.model;

import com.example.wordeng.model.enums.Difficulty;
import com.example.wordeng.model.enums.PartOfSpeech;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "words")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Word {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String text;

    private String transcription;

    @ElementCollection
    @CollectionTable(name = "word_translations", joinColumns = @JoinColumn(name = "word_id"))
    @Column(name = "translation")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @Builder.Default
    private List<String> translations = new ArrayList<>();

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @Builder.Default
    private List<String> examples = new ArrayList<>();

    @Column(name = "part_of_speech")
    @Enumerated(value = EnumType.STRING)
    private PartOfSpeech partOfSpeech;

    @Enumerated(value = EnumType.STRING)
    private Difficulty difficulty;

    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "created_by")
    private User createdBy;

    @ElementCollection
    @CollectionTable(name = "word_tags", joinColumns = @JoinColumn(name = "word_id"))
    @Column(name = "tag")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @Builder.Default
    private List<String> tags = new ArrayList<>();

    @Column(name = "created_at")
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
