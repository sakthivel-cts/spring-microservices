package com.example.timetable_service.controller;

import com.example.timetable_service.model.TimeTable;
import com.example.timetable_service.service.TimeTableService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController @AllArgsConstructor
@RequestMapping("/timetable")
public class TimeTableController {

    private final TimeTableService timeTableService;

    @GetMapping("/list")
    public List<TimeTable> getAllTimeTable() {
        return timeTableService.getAllTimeTable();
    }

    @GetMapping("/list/{className}")
    public List<TimeTable> getAllTimeTableByClassName(@PathVariable char className) {
        return timeTableService.getAllTimeTableByClassName(className);
    }
}
