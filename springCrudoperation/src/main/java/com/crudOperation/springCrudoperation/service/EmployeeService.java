package com.crudOperation.springCrudoperation.service;

import com.crudOperation.springCrudoperation.Repository.EmployeeRepository;
import com.crudOperation.springCrudoperation.dto.EmployeeRequest;
import com.crudOperation.springCrudoperation.dto.EmployeeResponse;
import com.crudOperation.springCrudoperation.mapper.EmployeeMapper;
import com.crudOperation.springCrudoperation.model.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;
    private final EmployeeMapper mapper;

    public EmployeeService(EmployeeRepository repo, EmployeeMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    // CREATE
    public EmployeeResponse addEmployee(EmployeeRequest dto) {
       // Employee emp =;
        Employee saved = repo.save( mapper.toEntity(dto));

        return mapper.toResponse(saved);
    }

    // READ ALL
    public List<EmployeeResponse> getAllEmployees() {
        return repo.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    // READ ONE
    public EmployeeResponse getEmployeeById(int id) {
        return repo.findById(id)
                .map(mapper::toResponse)
                .orElse(null);
    }

    // UPDATE
    public EmployeeResponse updateEmployee(int id, EmployeeRequest dto) {
        Employee existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        // ✅ MapStruct automatically copies updated fields
        mapper.updateEmployeeFromDto(dto, existing);

        Employee updated = repo.save(existing);
        return mapper.toResponse(updated);
    }

    // DELETE
    public boolean deleteEmployee(int id) {
        if (!repo.existsById(id)) return false;
        repo.deleteById(id);
        return true;
    }
}
