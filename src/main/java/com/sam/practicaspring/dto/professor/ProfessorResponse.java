package com.sam.practicaspring.dto.professor;

import com.sam.practicaspring.dto.profile.ProfileResponse;

public record ProfessorResponse(
        Long id,
        String documentNumber,
        int age,
        String name,
        String email,
        String department,
        ProfileResponse profile
) {
}
