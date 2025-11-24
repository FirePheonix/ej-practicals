package com.firepheonix.ej.employeemgmt;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
@Table(name = "dept_assignments")
public class DepartmentAssignment {
    @Id
    private Integer id;
    private String assignmentLabel;
    private int weeklyHours;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    @JsonBackReference
    private Employee employee;

    public DepartmentAssignment() {}
    public DepartmentAssignment(String assignmentLabel, int weeklyHours) {
        this.assignmentLabel = assignmentLabel;
        this.weeklyHours = weeklyHours;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getAssignmentLabel() { return assignmentLabel; }
    public void setAssignmentLabel(String assignmentLabel) { this.assignmentLabel = assignmentLabel; }
    public int getWeeklyHours() { return weeklyHours; }
    public void setWeeklyHours(int weeklyHours) { this.weeklyHours = weeklyHours; }
    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
}
