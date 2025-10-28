package com.sam.practicaspring.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Professor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String documentNumber;
    private int age;
    private String name;
    private String email;
    private String department;
    @OneToOne(mappedBy = "professor", cascade = CascadeType.ALL)
    private Profile profile;
}
