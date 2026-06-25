package com.example.student_service.controller;

import com.example.student_service.client.TimeTableClient;
import com.example.student_service.dto.TimeTableDto;
import com.example.student_service.model.Student;
import com.example.student_service.service.StudentService;
import com.example.student_service.service.TimeTableService;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController @AllArgsConstructor
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;
    private final TimeTableService timeTableService;
    private final TimeTableClient timeTableClient;

    @GetMapping("/list")
    public List<Student> getAllStudent() {
        return studentService.getAllStudent();
    }

    @GetMapping("/timetable/from/stud")
    public @NonNull List getTimeTable() {
        return timeTableService.getTimeTable();
    }

    @GetMapping("/timetable/from/stud/feign")
    public List<TimeTableDto> getTimeTableFromFeign() {
        return timeTableClient.getTimeTable();
    }
}
