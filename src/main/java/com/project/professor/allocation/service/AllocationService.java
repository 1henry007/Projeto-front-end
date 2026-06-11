package com.project.professor.allocation.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.professor.allocation.entity.Allocation;
import com.project.professor.allocation.repository.AllocationRepository;

@Service
public class AllocationService {

    @Autowired
    private AllocationRepository repository;

    public List<Allocation> findAll() {
        return repository.findAll();
    }

    public Allocation findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Allocation save(Allocation obj) {
        return repository.save(obj);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
