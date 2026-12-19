package com.example.smartindustry_ai.repository;

import com.example.smartindustry_ai.entity.PieceRechange;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PieceRechangeRepository extends JpaRepository<PieceRechange, Long> {
    List<PieceRechange> findByMachine_Code(String code);
}
