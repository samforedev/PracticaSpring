package com.sam.practicaspring.dto.profile;

public record ProfileCreate(
    String title,
    String university,
    String specialty,
    int yearOfExperience,
    Long professorId
) { }
