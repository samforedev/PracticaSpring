package com.sam.practicaspring.dto.profile;

public record ProfileResponse(
    Long id,
    String title,
    String university,
    String specialty,
    int yearOfExperience
) { }
