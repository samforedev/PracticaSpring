package com.sam.practicaspring.service.impl;

import com.sam.practicaspring.dto.profile.ProfileCreate;
import com.sam.practicaspring.dto.profile.ProfileResponse;
import com.sam.practicaspring.model.Professor;
import com.sam.practicaspring.model.Profile;
import com.sam.practicaspring.repository.IProfessorRepository;
import com.sam.practicaspring.repository.IProfileRepository;
import com.sam.practicaspring.service.IProfileService;
import com.sam.practicaspring.utils.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProfileService implements IProfileService {

    private final IProfileRepository profileRepository;
    private final IProfessorRepository professorRepository;

    @Override
    public List<ProfileResponse> findAll() {
        return profileRepository.findAll()
                .stream()
                .map(ObjectMapper::toProfileResponse)
                .toList();
    }

    @Override
    public ProfileResponse findById(Long id) {
        return  profileRepository.findById(id).map(ObjectMapper::toProfileResponse).orElse(null);
    }

    @Override
    public ProfileResponse save(ProfileCreate profileCreate) {
        Optional<Professor> professorFound = professorRepository.findById(profileCreate.professorId());
        if(professorFound.isEmpty())
            throw new RuntimeException("No se encontro el professor");

        Profile profile = ObjectMapper.toProfileEntity(profileCreate);
        profile.setProfessor(professorFound.get());
        Profile profileResponse = profileRepository.save(profile);
        return ObjectMapper.toProfileResponse(profileResponse);
    }

    @Override
    public void delete(Long id) {
        profileRepository.deleteById(id);
    }
}
