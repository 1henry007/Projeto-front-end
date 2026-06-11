package com.project.professor.allocation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.professor.allocation.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
