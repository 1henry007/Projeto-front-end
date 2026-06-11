package com.project.professor.allocation.repository;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.project.professor.allocation.entity.Course;
import com.project.professor.allocation.entity.Department;

@SpringBootTest
public class CourseRepositoryTest {

    @Autowired
    private CourseRepository repository;

    @Test
    public void saveCourseTest() {

        Department department = new Department();
        department.setId(1L);

        Course course = new Course();
        course.setName("Banco de Dados");
        course.setDepartment(department);

        Course savedCourse = repository.save(course);

        assertNotNull(savedCourse.getId());
    }
}