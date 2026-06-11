package com.project.professor.allocation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.professor.allocation.entity.Allocation;

public interface AllocationRepository extends JpaRepository<Allocation, Long> {
}
