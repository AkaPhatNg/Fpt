package com.example.fpt.repository;

import com.example.fpt.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Spring Data JPA cung cấp sẵn các phương thức CRUD
}