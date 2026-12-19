package com.example.smartindustry_ai.controller;

import com.example.smartindustry_ai.entity.Technicien;
import com.example.smartindustry_ai.service.TechnicienService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/techniciens")
@RequiredArgsConstructor
public class TechnicienController {
    private final TechnicienService service;

    @GetMapping
    public List<Technicien> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public Technicien one(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Technicien create(@RequestBody Technicien t) { return service.create(t); }

    @PutMapping("/{id}")
    public Technicien update(@PathVariable Long id, @RequestBody Technicien t) { return service.update(id, t); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}