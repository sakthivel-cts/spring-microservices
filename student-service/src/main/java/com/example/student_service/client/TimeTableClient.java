package com.example.student_service.client;

import com.example.student_service.dto.TimeTableDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "timetable-service")
public interface TimeTableClient {

    @GetMapping("/timetable/list")
    List<TimeTableDto> getTimeTable();
}
