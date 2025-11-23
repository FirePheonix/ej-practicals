package com.firepheonix.ej.employeemgmt.controller;

import com.firepheonix.ej.employeemgmt.Employee;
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

    public EmployeeApiController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @GetMapping("/employees")
    public List<Employee> list() {
        return employeeRepository.findAll();
    }

    @PostMapping("/employees")
    public Employee create(@RequestBody Employee employee) {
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
