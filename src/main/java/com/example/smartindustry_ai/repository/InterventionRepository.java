package com.example.smartindustry_ai.repository;

import com.example.smartindustry_ai.entity.Intervention;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InterventionRepository extends JpaRepository<Intervention, Long> {
    List<Intervention> findByMachine_CodeOrderByDateInterventionDesc(String code);
    Optional<Intervention> findFirstByMachine_CodeOrderByDateInterventionDesc(String code);
}