package com.example.timetable_service.service;

import com.example.timetable_service.model.TimeTable;
import com.example.timetable_service.repository.TimeTableRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service @AllArgsConstructor
public class TimeTableService {

    private final TimeTableRepository timeTableRepository;

    public List<TimeTable> getAllTimeTable() {
        return timeTableRepository.findAll();
    }

    public List<TimeTable> getAllTimeTableByClassName(char className) {
        return timeTableRepository.findAllByClassName(className);
    }
}
