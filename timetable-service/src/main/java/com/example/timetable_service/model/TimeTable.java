package com.example.timetable_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Setter @Getter @ToString
@AllArgsConstructor @NoArgsConstructor
@Entity
public class TimeTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String monday;
    private String tuesday;
    private String wednesday;
    private String thursday;
    private String friday;

    private char className;
}
