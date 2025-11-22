package com.firepheonix.ej.employeemgmt.repository;

import com.firepheonix.ej.employeemgmt.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
