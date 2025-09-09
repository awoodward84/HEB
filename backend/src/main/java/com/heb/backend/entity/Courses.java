package com.heb.backend.entity;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import jakarta.persistence.Index;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "courses", indexes = {
        @Index(name = "idx_courses_name_city_state", columnList = "name, city, state")})
public class Courses {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Auto-increment
    @Column(name = "id", nullable = false)
    private int id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "city", nullable = false)
    private String city;

    @Column(name = "state", nullable = false)
    private String state;

    @Column(name = "par", nullable = false)
    private int par;

    @Column(name = "created_at", nullable = false, updatable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

}