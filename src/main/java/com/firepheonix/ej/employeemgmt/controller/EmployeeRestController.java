package com.firepheonix.ej.employeemgmt.controller;

import com.firepheonix.ej.employeemgmt.DepartmentAssignment;
import com.firepheonix.ej.employeemgmt.Employee;
import com.firepheonix.ej.employeemgmt.repository.DepartmentAssignmentRepository;
import com.firepheonix.ej.employeemgmt.repository.EmployeeRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeRestController {

    private final EmployeeRepository employeeRepository;
    private final DepartmentAssignmentRepository assignmentRepository;

    public EmployeeRestController(
            EmployeeRepository employeeRepository,
            DepartmentAssignmentRepository assignmentRepository) {
        this.employeeRepository = employeeRepository;
        this.assignmentRepository = assignmentRepository;
    }

    @GetMapping
    public List<Employee> listEmployees() {
        return employeeRepository.findAll();
    }

    @PostMapping
    public Employee createEmployee(@Valid @RequestBody Employee employee) {
        return employeeRepository.save(employee);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable int id) {
        return employeeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable int id,
            @Valid @RequestBody Employee updated) {

        return employeeRepository.findById(id)
                .map(employee -> {
                    employee.setFullName(updated.getFullName());
                    employee.setWorkEmail(updated.getWorkEmail());
                    employee.setJobTitle(updated.getJobTitle());
                    employee.setOfficePhone(updated.getOfficePhone());
                    employee.setProfileUrl(updated.getProfileUrl());
                    return ResponseEntity.ok(employeeRepository.save(employee));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id) {
        if (!employeeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        employeeRepository.deleteById(id);
        return ResponseEntity.ok("Employee record removed");
    }

    @GetMapping("/search/name/{name}")
    public List<Employee> searchByExactName(@PathVariable String name) {
        return employeeRepository.findByFullName(name);
    }

    @GetMapping("/search/name/contains/{keyword}")
    public List<Employee> searchByNameFragment(@PathVariable String keyword) {
        return employeeRepository.findByFullNameContaining(keyword);
    }

    @GetMapping("/search/email/{email}")
    public List<Employee> searchByEmail(@PathVariable String email) {
        return employeeRepository.findByWorkEmail(email);
    }

    @GetMapping("/search/title/contains/{fragment}")
    public List<Employee> searchByJobTitle(@PathVariable String fragment) {
        return employeeRepository.findByJobTitleContaining(fragment);
    }

    @GetMapping("/page")
    public Page<Employee> pageEmployees(Pageable pageable) {
        return employeeRepository.findAll(pageable);
    }

    @GetMapping("/sort/name")
    public List<Employee> sortByName() {
        return employeeRepository.findAll(Sort.by("fullName"));
    }

    @PostMapping("/{employeeId}/assignments")
    public ResponseEntity<DepartmentAssignment> addAssignment(
            @PathVariable int employeeId,
            @Valid @RequestBody DepartmentAssignment assignment) {

        return employeeRepository.findById(employeeId)
                .map(employee -> {
                    assignment.setEmployee(employee);
                    return ResponseEntity.ok(assignmentRepository.save(assignment));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}