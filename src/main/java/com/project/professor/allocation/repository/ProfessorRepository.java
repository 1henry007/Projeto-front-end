package com.project.professor.allocation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.professor.allocation.entity.Professor;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}
