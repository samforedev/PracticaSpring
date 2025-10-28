package com.sam.practicaspring.service.impl;

import com.sam.practicaspring.dto.professor.ProfessorCreate;
import com.sam.practicaspring.dto.professor.ProfessorResponse;
import com.sam.practicaspring.model.Professor;
import com.sam.practicaspring.repository.IProfessorRepository;
import com.sam.practicaspring.service.IProfessorService;
import com.sam.practicaspring.utils.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfessorService implements IProfessorService {

    private final IProfessorRepository professorRepository;

    @Override
    public List<ProfessorResponse> findAll() {
        return professorRepository.findAll()
                .stream()
                .map(ObjectMapper::toProfessorResponse)
                .toList();
    }

    @Override
    public ProfessorResponse findById(Long id) {
        return professorRepository.findById(id).map(ObjectMapper::toProfessorResponse).orElse(null);
    }

    @Override
    public ProfessorResponse save(ProfessorCreate professorCreate) {
        Professor professorToSave = ObjectMapper.toProfessorEntity(professorCreate);
        Professor professorResponse = professorRepository.save(professorToSave);
        return ObjectMapper.toProfessorResponse(professorResponse);
    }

    @Override
    public void delete(Long id) {
        professorRepository.deleteById(id);
    }


}
