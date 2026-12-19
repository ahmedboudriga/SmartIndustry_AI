package com.example.smartindustry_ai.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Intervention {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "machine_id")
    private Machine machine;

    @ManyToOne(optional = false)
    @JoinColumn(name = "technicien_id")
    private Technicien technicien;

    private String type;
    private LocalDate dateIntervention;
    @Column(length = 1000)
    private String description;
    private Double dureeHeures;
}
