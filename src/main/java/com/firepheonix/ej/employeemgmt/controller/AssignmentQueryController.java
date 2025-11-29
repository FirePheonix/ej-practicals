package com.firepheonix.ej.employeemgmt.controller;

import com.firepheonix.ej.employeemgmt.DepartmentAssignment;
import com.firepheonix.ej.employeemgmt.repository.DepartmentAssignmentRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/assignments")
public class AssignmentQueryController {

    private final DepartmentAssignmentRepository assignmentRepository;

    public AssignmentQueryController(DepartmentAssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    @GetMapping
    public List<DepartmentAssignment> listAssignments() {
        return assignmentRepository.findAll();
    }
}