package com.sam.practicaspring.dto.professor;

import com.sam.practicaspring.dto.profile.ProfileCreate;

public record ProfessorCreate(
    String documentNumber,
    int age,
    String name,
    String email,
    String department
) { }
