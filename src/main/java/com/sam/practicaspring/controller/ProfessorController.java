package com.sam.practicaspring.controller;

import com.sam.practicaspring.dto.professor.ProfessorCreate;
import com.sam.practicaspring.dto.professor.ProfessorResponse;
import com.sam.practicaspring.service.IProfessorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professors")
@RequiredArgsConstructor
public class ProfessorController {
    private final IProfessorService professorService;

    @GetMapping
    public ResponseEntity<List<ProfessorResponse>> findAll() {
        return ResponseEntity.ok(professorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfessorResponse> getById(@PathVariable Long id) {
        ProfessorResponse professor = professorService.findById(id);
        return (professor != null) ? ResponseEntity.ok(professor) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<ProfessorResponse> create(@RequestBody ProfessorCreate professorCreate) {
        return ResponseEntity.status(201).body(professorService.save(professorCreate));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        professorService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
