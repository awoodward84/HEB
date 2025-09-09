package com.heb.backend.entity;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.Index;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "players", indexes = @Index(name = "idx_players_name", columnList = "name"))
public class Players {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Auto-increment
    @Column(name = "id", nullable = false)
    private int id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "handicap", nullable = false)
    private BigDecimal handicap;

    @Column(name = "created_at", nullable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

}