package com.example.smartindustry_ai.service;

import com.example.smartindustry_ai.entity.Technicien;
import com.example.smartindustry_ai.repository.TechnicienRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TechnicienService {
    private final TechnicienRepository repo;

    public List<Technicien> findAll() { return repo.findAll(); }

    public Technicien findById(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Technicien introuvable : " + id));
    }

    public Technicien create(Technicien t) { return repo.save(t); }

    public Technicien update(Long id, Technicien d) {
        Technicien t = findById(id);
        t.setNom(d.getNom());
        t.setPrenom(d.getPrenom());
        t.setSpecialite(d.getSpecialite());
        t.setTelephone(d.getTelephone());
        return repo.save(t);
    }

    public void delete(Long id) { repo.delete(findById(id)); }
}
