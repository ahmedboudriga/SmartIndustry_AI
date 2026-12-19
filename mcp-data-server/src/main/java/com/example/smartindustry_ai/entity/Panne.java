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
public class Panne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "machine_id")
    private Machine machine;

    private String codeErreur;
    @Column(length = 1000)
    private String description;
    private LocalDate datePanne;
    private String gravite;
    @Column(length = 1000)
    private String cause;
    @Column(length = 1000)
    private String solutionAppliquee;
    private boolean resolue;
}
