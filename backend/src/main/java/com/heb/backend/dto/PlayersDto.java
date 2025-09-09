package com.heb.backend.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class PlayersDto {
    private int id;
    private String name;
    private BigDecimal handicap;
}
