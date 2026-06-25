package com.example.student_service.dto;

import lombok.*;

@Setter @Getter @ToString
@AllArgsConstructor @NoArgsConstructor
public class TimeTableDto {

    private Integer id;

    private String monday;
    private String tuesday;
    private String wednesday;
    private String thursday;
    private String friday;

    private char className;
}
