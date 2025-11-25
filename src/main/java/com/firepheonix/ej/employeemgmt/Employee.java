package com.firepheonix.ej.employeemgmt;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Employee full name is required")
    private String fullName;

    @NotBlank(message = "Work email is required")
    @Email(message = "Please provide a valid work email address")
    private String workEmail;

    @NotBlank(message = "Job title is required")
    private String jobTitle;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<DepartmentAssignment> assignments = new ArrayList<>();

    public Employee() {}
    public Employee(String fullName, String workEmail, String jobTitle) {
        this.fullName = fullName;
        this.workEmail = workEmail;
        this.jobTitle = jobTitle;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getWorkEmail() { return workEmail; }
    public void setWorkEmail(String workEmail) { this.workEmail = workEmail; }
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public List<DepartmentAssignment> getAssignments() { return assignments; }
    public void setAssignments(List<DepartmentAssignment> assignments) { this.assignments = assignments; }
}
