package com.example.student_service.model;

import jakarta.persistence.*;
import lombok.*;

@Setter @Getter @ToString
@AllArgsConstructor @NoArgsConstructor
@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;
}
