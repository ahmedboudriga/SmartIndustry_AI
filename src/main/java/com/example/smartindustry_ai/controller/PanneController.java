package com.example.smartindustry_ai.controller;

import com.example.smartindustry_ai.entity.Panne;
import com.example.smartindustry_ai.service.PanneService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pannes")
@RequiredArgsConstructor
public class PanneController {
    private final PanneService service;

    @GetMapping
    public List<Panne> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public Panne one(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Panne create(@RequestBody Panne p) { return service.create(p); }

    @PutMapping("/{id}")
    public Panne update(@PathVariable Long id, @RequestBody Panne p) { return service.update(id, p); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}