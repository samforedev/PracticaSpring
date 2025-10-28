package com.sam.practicaspring.controller;

import com.sam.practicaspring.dto.profile.ProfileResponse;
import com.sam.practicaspring.service.impl.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/profiles")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @GetMapping
    public ResponseEntity<List<ProfileResponse>> getAll(){
        return ResponseEntity.ok(profileService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfileResponse> getById(@PathVariable Long id) {
        ProfileResponse profile = profileService.findById(id);
        return (profile != null) ? ResponseEntity.ok(profile) : ResponseEntity.notFound().build();
    }

    

}
