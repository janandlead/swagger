package com.durgasoft.swagger.controller;

import com.durgasoft.swagger.model.Employee;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Tag(name = "Employee Management", description = "Employee REST APIs")
@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Operation(summary = "Get all employees")
    @GetMapping
    public List<Employee> getEmployees() {
        return List.of(
            new Employee(1L, "Anand", "IT"),
            new Employee(2L, "Ravi", "HR")
        );
    }

    @Operation(summary = "Get employee by ID",
               description = "Returns a sample employee with the requested ID")
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id) {
        return new Employee(id, "Anand", "IT");
    }

    @Operation(summary = "Create employee",
               description = "Returns the submitted employee without storing it")
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employee;
    }
}
