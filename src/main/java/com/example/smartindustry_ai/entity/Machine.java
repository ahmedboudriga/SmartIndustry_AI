package com.example.smartindustry_ai.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
    @Getter
    @Setter
    @NoArgsConstructor
    public class Machine {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(unique = true, nullable = false)
        private String code;

        private String nom;
        private String type;
        private String localisation;

        @Enumerated(EnumType.STRING)
        private StatutMachine statut;

        private LocalDate dateInstallation;

        @OneToMany(mappedBy = "machine", cascade = CascadeType.REMOVE)
        @JsonIgnore
        private List<Intervention> interventions = new ArrayList<>();

        @OneToMany(mappedBy = "machine", cascade = CascadeType.REMOVE)
        @JsonIgnore
        private List<Panne> pannes = new ArrayList<>();

        @OneToMany(mappedBy = "machine", cascade = CascadeType.REMOVE)
        @JsonIgnore
        private List<PieceRechange> pieces = new ArrayList<>();
    }

