package com.sam.practicaspring.service;

import com.sam.practicaspring.dto.professor.ProfessorCreate;
import com.sam.practicaspring.dto.professor.ProfessorResponse;

import java.util.List;

public interface IProfessorService {
    List<ProfessorResponse> findAll();
    ProfessorResponse findById(Long id);
    ProfessorResponse save(ProfessorCreate professorCreate);
    void delete(Long id);
}
