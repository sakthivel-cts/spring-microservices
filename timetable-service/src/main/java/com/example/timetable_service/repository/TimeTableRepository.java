package com.example.timetable_service.repository;

import com.example.timetable_service.model.TimeTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TimeTableRepository extends JpaRepository<TimeTable, Integer> {

    List<TimeTable> findAllByClassName(char className);
}
