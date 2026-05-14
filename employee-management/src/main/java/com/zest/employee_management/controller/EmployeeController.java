package com.zest.employee_management.controller;

import com.zest.employee_management.entity.Employee;
import com.zest.employee_management.repository.EmployeeRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repository;

    // CREATE EMPLOYEE
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {

        return repository.save(employee);
    }

    // GET ALL EMPLOYEES WITH PAGINATION + SORTING
    @GetMapping
    public Page<Employee> getAllEmployees(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size,

            @RequestParam(defaultValue = "id") String sortBy
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy)
        );

        return repository.findAll(pageable);
    }

    // GET EMPLOYEE BY ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {

        return repository.findById(id).orElse(null);
    }

    // UPDATE EMPLOYEE
    @PutMapping("/{id}")
    public Employee updateEmployee(

            @PathVariable Long id,

            @RequestBody Employee employee
    ) {

        Employee oldEmployee = repository
                .findById(id)
                .orElse(null);

        if (oldEmployee == null) {
            return null;
        }

        oldEmployee.setName(employee.getName());
        oldEmployee.setEmail(employee.getEmail());
        oldEmployee.setDepartment(employee.getDepartment());
        oldEmployee.setPosition(employee.getPosition());
        oldEmployee.setSalary(employee.getSalary());
        oldEmployee.setDateOfJoining(employee.getDateOfJoining());

        return repository.save(oldEmployee);
    }

    // DELETE EMPLOYEE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {

        repository.deleteById(id);

        return "Employee Deleted Successfully";
    }
}