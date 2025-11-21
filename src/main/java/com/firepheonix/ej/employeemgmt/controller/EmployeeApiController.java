package com.firepheonix.ej.employeemgmt.controller;

import com.firepheonix.ej.employeemgmt.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
public class EmployeeApiController {
    private final List<Employee> store = new ArrayList<>();
    private final AtomicInteger seq = new AtomicInteger(1);

  public EmployeeApiController() {
        Employee e1 = new Employee("Aisha Khan", "aisha.khan@company.example", "Software Engineer");
        e1.setId(seq.getAndIncrement());
        store.add(e1);
    }

    @GetMapping("/employees")
    public List<Employee> list() { return store; }

    @PostMapping("/employees")
    public Employee create(@RequestBody Employee employee) {
        employee.setId(seq.getAndIncrement());
        store.add(employee);
        return employee;
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<Employee> get(@PathVariable int id) {
        return store.stream().filter(e -> e.getId() == id).findFirst()
                .map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
