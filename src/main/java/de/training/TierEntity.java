package de.training;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tier")
public class TierEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String tiername;
    private Integer tieralter;
    private String rasse;
    private String krankheit;
}
