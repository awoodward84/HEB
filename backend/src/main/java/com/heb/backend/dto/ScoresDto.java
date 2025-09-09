package com.heb.backend.dto;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ScoresDto {
    private int id;
    private String playerName;
    private double playerHandicap;
    private String courseName;
    private String courseCity;
    private String courseState;
    private int score;
    private LocalDate datePlayed;
}