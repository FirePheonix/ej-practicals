package com.firepheonix.ej.employeemgmt.controller;

import com.firepheonix.ej.employeemgmt.DepartmentAssignment;
import com.firepheonix.ej.employeemgmt.Employee;
import com.firepheonix.ej.employeemgmt.repository.DepartmentAssignmentRepository;
import com.firepheonix.ej.employeemgmt.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeApiController {
    private final EmployeeRepository employeeRepository;
    private final DepartmentAssignmentRepository assignmentRepository;

    public EmployeeApiController(EmployeeRepository employeeRepository, DepartmentAssignmentRepository assignmentRepository) {
        this.employeeRepository = employeeRepository;
        this.assignmentRepository = assignmentRepository;
    }

    @GetMapping("/employees")
    public List<Employee> list() {
        return employeeRepository.findAll();
    }

    @PostMapping("/employees")
    public Employee create(@jakarta.validation.Valid @RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<Employee> get(@PathVariable int id) {
        return employeeRepository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/employees/search/name/contains/{keyword}")
    public List<Employee> searchName(@PathVariable String keyword) {
        return employeeRepository.findByFullNameContaining(keyword);
    }

    @GetMapping("/employees/page")
    public Page<Employee> page(Pageable pageable) {
        return employeeRepository.findAll(pageable);
    }

    @GetMapping("/employees/sort/name")
    public List<Employee> sortByName() {
        return employeeRepository.findAll(Sort.by("fullName"));
    }
}

    @GetMapping("/assignments")
    public java.util.List<DepartmentAssignment> listAssignments() {
        return assignmentRepository.findAll();
    }

    @PostMapping("/employees/{employeeId}/assignments")
    public ResponseEntity<DepartmentAssignment> addAssignment(@PathVariable int employeeId, @RequestBody DepartmentAssignment assignment) {
        return employeeRepository.findById(employeeId).map(emp -> {
            assignment.setEmployee(emp);
            return ResponseEntity.ok(assignmentRepository.save(assignment));
        }).orElse(ResponseEntity.notFound().build());
    }


