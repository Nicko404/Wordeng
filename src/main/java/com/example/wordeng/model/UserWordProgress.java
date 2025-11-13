package com.example.wordeng.model;

import com.example.wordeng.model.enums.Strength;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "user_word_progress")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserWordProgress {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "word_id")
    private Word word;

    @Column(name = "e_factor")
    private Float eFactor;

    private Integer interval;

    @Column(name = "next_review_day")
    private LocalDateTime nextReviewDay;

    @Column(name = "last_review_at")
    private LocalDateTime lastReviewedAt;

    private Integer repetition;

    @Enumerated(value = EnumType.STRING)
    private Strength strength;

    private String notes;

    @Column(name = "created_at")
    @CreationTimestamp
    private LocalDateTime createdAt;

    @Column(name = "update_at")
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
