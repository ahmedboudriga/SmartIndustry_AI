package com.example.smartindustry_ai.service;

import com.example.smartindustry_ai.entity.Intervention;
import com.example.smartindustry_ai.repository.InterventionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InterventionService {
    private final InterventionRepository repo;

    public List<Intervention> findAll() { return repo.findAll(); }

    public Intervention findById(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Intervention introuvable : " + id));
    }

    public Intervention create(Intervention i) { return repo.save(i); }

    public Intervention update(Long id, Intervention d) {
        Intervention i = findById(id);
        i.setMachine(d.getMachine());
        i.setTechnicien(d.getTechnicien());
        i.setType(d.getType());
        i.setDateIntervention(d.getDateIntervention());
        i.setDescription(d.getDescription());
        i.setDureeHeures(d.getDureeHeures());
        return repo.save(i);
    }

    public void delete(Long id) { repo.delete(findById(id)); }
}
