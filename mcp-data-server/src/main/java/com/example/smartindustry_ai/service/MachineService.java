package com.example.smartindustry_ai.service;

import com.example.smartindustry_ai.entity.Machine;
import com.example.smartindustry_ai.repository.MachineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MachineService {
    private final MachineRepository repo;

    public List<Machine> findAll() { return repo.findAll(); }

    public Machine findById(Long id) {
        return repo.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Machine introuvable : " + id));
    }

    public Machine create(Machine m) { return repo.save(m); }

    public Machine update(Long id, Machine d) {
        Machine m = findById(id);
        m.setCode(d.getCode());
        m.setNom(d.getNom());
        m.setType(d.getType());
        m.setLocalisation(d.getLocalisation());
        m.setStatut(d.getStatut());
        m.setDateInstallation(d.getDateInstallation());
        return repo.save(m);
    }

    public void delete(Long id) { repo.delete(findById(id)); }
}