package com.project.professor.allocation.repository;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.project.professor.allocation.entity.Department;

@SpringBootTest
public class DepartmentRepositoryTest {

    @Autowired
    private DepartmentRepository repository;

    @Test
    public void saveDepartmentTest() {

        Department department = new Department();
        department.setName("Física");

        Department savedDepartment = repository.save(department);

        assertNotNull(savedDepartment.getId());
    }
}