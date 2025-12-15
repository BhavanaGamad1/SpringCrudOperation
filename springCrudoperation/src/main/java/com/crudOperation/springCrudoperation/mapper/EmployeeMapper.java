package com.crudOperation.springCrudoperation.mapper;

import com.crudOperation.springCrudoperation.dto.EmployeeRequest;
import com.crudOperation.springCrudoperation.dto.EmployeeResponse;
import com.crudOperation.springCrudoperation.model.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {
    // DTO → Entity
    Employee toEntity(EmployeeRequest dto);

    // Entity → DTO
    EmployeeResponse toResponse(Employee emp);

    // Update existing entity from DTO
    void updateEmployeeFromDto(EmployeeRequest dto, @MappingTarget Employee entity);
}
