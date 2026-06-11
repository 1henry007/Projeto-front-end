package com.project.professor.allocation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.project.professor.allocation.entity.Allocation;
import com.project.professor.allocation.service.AllocationService;

@RestController
@RequestMapping("/allocations")
public class AllocationController {

    @Autowired
    private AllocationService service;

    @GetMapping
    public List<Allocation> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Allocation getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Allocation create(@RequestBody Allocation obj) {
        return service.save(obj);
    }

    @PutMapping("/{id}")
    public Allocation update(@PathVariable Long id, @RequestBody Allocation obj) {
        obj.setId(id);
        return service.save(obj);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
