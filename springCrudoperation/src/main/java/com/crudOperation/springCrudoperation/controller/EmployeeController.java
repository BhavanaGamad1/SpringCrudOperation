package com.crudOperation.springCrudoperation.controller;

import com.crudOperation.springCrudoperation.dto.EmployeeRequest;
import com.crudOperation.springCrudoperation.dto.EmployeeResponse;
import com.crudOperation.springCrudoperation.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private  EmployeeService service;

    @PostMapping()
    public EmployeeResponse addEmployee(@RequestBody(required = false) EmployeeRequest dto) {
        return service.addEmployee(dto);
    }

    @GetMapping
    public List<EmployeeResponse> getAllEmployees() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
   public EmployeeResponse getEmployee(@RequestParam(required = false) int id) {
       return service.getEmployeeById(id);
    }

    @GetMapping("/specific")
    public ResponseEntity<?> getEmployee(@RequestParam Integer id) {
        if (id == null ) {
            System.out.println("Inside if statement");
            return ResponseEntity
                    .badRequest()
                    .body("Invalid ID: ID must not be null number");
        }
        EmployeeResponse response = service.getEmployeeById(id);

        if (response == null) {
            return ResponseEntity
                    .status(404)
                    .body("Employee not found for ID: " + id);
        }
        System.out.println(response);

        return ResponseEntity.ok(response);
    }



    @PutMapping("/{id}")
    public EmployeeResponse updateEmployee(
            @PathVariable int id,
            @RequestBody EmployeeRequest dto) {
        return service.updateEmployee(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return service.deleteEmployee(id)
                ? "Deleted Successfully"
                : "Employee Not Found";
    }
}
