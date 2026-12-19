package com.example.smartindustry_ai.service;

import com.example.smartindustry_ai.entity.Panne;
import com.example.smartindustry_ai.repository.PanneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PanneService {
    private final PanneRepository repo;

    public List<Panne> findAll() { return repo.findAll(); }

    public Panne findById(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Panne introuvable : " + id));
    }

    public Panne create(Panne p) { return repo.save(p); }

    public Panne update(Long id, Panne d) {
        Panne p = findById(id);
        p.setMachine(d.getMachine());
        p.setCodeErreur(d.getCodeErreur());
        p.setDescription(d.getDescription());
        p.setDatePanne(d.getDatePanne());
        p.setGravite(d.getGravite());
        p.setCause(d.getCause());
        p.setSolutionAppliquee(d.getSolutionAppliquee());
        p.setResolue(d.isResolue());
        return repo.save(p);
    }

    public void delete(Long id) { repo.delete(findById(id)); }
}