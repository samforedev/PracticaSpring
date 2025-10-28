package com.sam.practicaspring.service;

import com.sam.practicaspring.dto.profile.ProfileCreate;
import com.sam.practicaspring.dto.profile.ProfileResponse;

import java.util.List;

public interface IProfileService {
    List<ProfileResponse> findAll();
    ProfileResponse findById(Long id);
    ProfileResponse save(ProfileCreate profileCreate);
    void delete(Long id);
}
