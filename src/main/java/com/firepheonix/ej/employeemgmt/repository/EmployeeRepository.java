package com.firepheonix.ej.employeemgmt.repository;

import com.firepheonix.ej.employeemgmt.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    List<Employee> findByFullName(String fullName);

    List<Employee> findByFullNameContaining(String keyword);

    List<Employee> findByWorkEmail(String workEmail);

    List<Employee> findByJobTitleContaining(String jobTitleFragment);
}