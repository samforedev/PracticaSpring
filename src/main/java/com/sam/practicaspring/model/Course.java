package com.sam.practicaspring.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String courseName;
    private String faculty;
    private int creditNumber;
    private int hours;
    @ManyToOne
    @JoinColumn(name="professor_id")
    private Professor professor;
    @ManyToMany(mappedBy = "courses")
    private List<Student> students;

}
