package com.example.smartindustry_ai.repository;

import com.example.smartindustry_ai.entity.Machine;
import com.example.smartindustry_ai.entity.StatutMachine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MachineRepository extends JpaRepository<Machine, Long> {
    Optional<Machine> findByCode(String code);
    List<Machine> findByStatut(StatutMachine statut);
}
