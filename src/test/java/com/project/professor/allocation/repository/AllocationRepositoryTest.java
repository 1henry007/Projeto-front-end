package com.project.professor.allocation.repository;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.time.LocalTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.project.professor.allocation.entity.Allocation;
import com.project.professor.allocation.entity.Course;
import com.project.professor.allocation.entity.Professor;

@SpringBootTest
public class AllocationRepositoryTest {

    @Autowired
    private AllocationRepository repository;

    @Test
    public void saveAllocationTest() {

        Professor professor = new Professor();
        professor.setId(1L);

        Course course = new Course();
        course.setId(1L);

        Allocation allocation = new Allocation();

        allocation.setDay(java.time.DayOfWeek.MONDAY);
        allocation.setStartHour(LocalTime.of(8, 0));
        allocation.setEndHour(LocalTime.of(10, 0));

        allocation.setProfessor(professor);
        allocation.setCourse(course);

        Allocation savedAllocation = repository.save(allocation);

        assertNotNull(savedAllocation.getId());
    }
}