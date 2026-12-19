package com.example.smartindustry_ai.controller;

import com.example.smartindustry_ai.entity.Intervention;
import com.example.smartindustry_ai.service.InterventionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interventions")
@RequiredArgsConstructor
public class InterventionController {
    private final InterventionService service;

    @GetMapping
    public List<Intervention> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public Intervention one(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Intervention create(@RequestBody Intervention i) { return service.create(i); }

    @PutMapping("/{id}")
    public Intervention update(@PathVariable Long id, @RequestBody Intervention i) { return service.update(id, i); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
