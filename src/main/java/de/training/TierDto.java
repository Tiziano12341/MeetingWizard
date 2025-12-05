package de.training;

import lombok.Data;

@Data
public class TierDto {
    private Integer id;

    private String tiername;
    private Integer tieralter;
    private String rasse;
    private String krankheit;
}
