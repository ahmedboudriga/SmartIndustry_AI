package com.example.smartindustry_ai.service;

import com.example.smartindustry_ai.entity.PieceRechange;
import com.example.smartindustry_ai.repository.PieceRechangeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PieceRechangeService {
    private final PieceRechangeRepository repo;

    public List<PieceRechange> findAll() { return repo.findAll(); }

    public PieceRechange findById(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Pièce introuvable : " + id));
    }

    public PieceRechange create(PieceRechange p) { return repo.save(p); }

    public PieceRechange update(Long id, PieceRechange d) {
        PieceRechange p = findById(id);
        p.setMachine(d.getMachine());
        p.setReference(d.getReference());
        p.setNom(d.getNom());
        p.setQuantiteStock(d.getQuantiteStock());
        p.setPrixUnitaire(d.getPrixUnitaire());
        return repo.save(p);
    }

    public void delete(Long id) { repo.delete(findById(id)); }
}