package com.example.smartindustry_ai.controller;

import com.example.smartindustry_ai.entity.PieceRechange;
import com.example.smartindustry_ai.service.PieceRechangeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pieces")
@RequiredArgsConstructor
public class PieceRechangeController {
    private final PieceRechangeService service;

    @GetMapping
    public List<PieceRechange> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public PieceRechange one(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PieceRechange create(@RequestBody PieceRechange p) { return service.create(p); }

    @PutMapping("/{id}")
    public PieceRechange update(@PathVariable Long id, @RequestBody PieceRechange p) { return service.update(id, p); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}