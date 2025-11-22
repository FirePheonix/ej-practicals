package com.firepheonix.ej.employeemgmt;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    private Integer id;
    private String fullName;
    private String workEmail;
    private String jobTitle;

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
}
