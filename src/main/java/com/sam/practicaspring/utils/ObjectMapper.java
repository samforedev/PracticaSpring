package com.sam.practicaspring.utils;

import com.sam.practicaspring.dto.professor.ProfessorCreate;
import com.sam.practicaspring.dto.professor.ProfessorResponse;
import com.sam.practicaspring.dto.profile.ProfileCreate;
import com.sam.practicaspring.dto.profile.ProfileResponse;
import com.sam.practicaspring.model.Professor;
import com.sam.practicaspring.model.Profile;

public class ObjectMapper {

    private ObjectMapper() {}

    /* Professor */
    public static ProfessorResponse toProfessorResponse(Professor professor) {
        if (professor == null)
            return null;

        return new ProfessorResponse(
                professor.getId(),
                professor.getDocumentNumber(),
                professor.getAge(),
                professor.getName(),
                professor.getEmail(),
                professor.getDepartment(),
                toProfileResponse(professor.getProfile())
        );

    }

    public static Professor toProfessorEntity(ProfessorCreate create) {
        if (create == null)
            return null;

        Professor professor = new Professor();
        professor.setDocumentNumber(create.documentNumber());
        professor.setAge(create.age());
        professor.setName(create.name());
        professor.setEmail(create.email());
        professor.setDepartment(create.department());
        return professor;
    }

    /* Profile */
    public static ProfileResponse toProfileResponse(Profile profile) {
        if (profile == null)
            return null;

        return new ProfileResponse(
                profile.getId(),
                profile.getTitle(),
                profile.getUniversity(),
                profile.getSpecialty(),
                profile.getYearOfExperience()
        );
    }

    public static Profile toProfileEntity(ProfileCreate create) {
        if (create == null)
            return null;
        Profile profile = new Profile();
        profile.setTitle(create.title());
        profile.setUniversity(create.university());
        profile.setSpecialty(create.specialty());
        profile.setYearOfExperience(create.yearOfExperience());
        return profile;
    }

}
