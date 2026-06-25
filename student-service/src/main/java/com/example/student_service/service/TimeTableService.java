package com.example.student_service.service;

import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service @AllArgsConstructor
public class TimeTableService {

    private final RestTemplate restTemplate;

    public @NonNull List getTimeTable() {
        return Objects.requireNonNull(restTemplate.getForObject(
                "http://localhost:8091/timetable/list",
                ArrayList.class
        ));
    }
}
