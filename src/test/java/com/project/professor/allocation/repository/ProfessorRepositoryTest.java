package com.project.professor.allocation.repository;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.project.professor.allocation.entity.Department;
import com.project.professor.allocation.entity.Professor;

@SpringBootTest
public class ProfessorRepositoryTest {

    @Autowired
    private ProfessorRepository repository;

    @Test
    public void saveProfessorTest() {

        Department department = new Department();
        department.setId(1L);

        Professor professor = new Professor();
        professor.setName("Professor Teste");
        professor.setCpf("99999999999");
        professor.setDepartment(department);

        Professor savedProfessor = repository.save(professor);

        assertNotNull(savedProfessor.getId());
    }
}