package com.example.smartindustry_ai.repository;

import com.example.smartindustry_ai.entity.Panne;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PanneRepository extends JpaRepository<Panne, Long> {
    List<Panne> findByMachine_CodeOrderByDatePanneDesc(String code);
    List<Panne> findByCodeErreur(String codeErreur);
}
