package com.heb.backend.entity;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "scores")
public class Scores {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Auto-increment
    @Column(name = "id", nullable = false)
    private int id;

    @ManyToOne
    @JoinColumn(name = "player_id", nullable = false)
    private Players playerId;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Courses courseId;

    @Column(name = "score", nullable = false)
    private int score;

    @Column(name = "played_on", nullable = false)
    private LocalDate datePlayed;

    @Column(name = "created_at", nullable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;
}