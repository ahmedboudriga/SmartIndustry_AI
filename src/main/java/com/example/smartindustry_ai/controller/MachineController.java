package com.example.smartindustry_ai.controller;

import com.example.smartindustry_ai.entity.Machine;
import com.example.smartindustry_ai.service.MachineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/machines")
@RequiredArgsConstructor
public class MachineController {
    private final MachineService service;

    @GetMapping
    public List<Machine> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public Machine one(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Machine create(@RequestBody Machine m) { return service.create(m); }

    @PutMapping("/{id}")
    public Machine update(@PathVariable Long id, @RequestBody Machine m) { return service.update(id, m); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}
