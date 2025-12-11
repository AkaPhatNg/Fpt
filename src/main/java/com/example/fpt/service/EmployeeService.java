package com.example.fpt.service;

import com.example.fpt.model.Employee;
import com.example.fpt.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    // Constructor Injection
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // 1. getEmployees: Lấy tất cả nhân viên
    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    // *** Phương thức bổ sung để sửa lỗi: Tìm kiếm theo ID ***
    public Employee getEmployeeById(Long id) {
        Optional<Employee> optional = employeeRepository.findById(id);
        if (optional.isPresent()) {
            return optional.get();
        } else {
            // Ném ngoại lệ khi không tìm thấy nhân viên
            throw new RuntimeException("Employee not found for id :: " + id);
        }
    }
    // *******************************************************

    // 2. addEmployees: Thêm nhân viên mới
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // 3. updateEmployee: Cập nhật nhân viên
    public Employee updateEmployee(Employee employee) {
        // Chỉ cần kiểm tra ID có tồn tại không trước khi update,
        // sau đó gọi save() với entity có ID
        Optional<Employee> existingEmployee = employeeRepository.findById(employee.getId());

        if (existingEmployee.isPresent()) {
            // Lấy object hiện tại để đảm bảo các trường khác được giữ nguyên nếu cần
            Employee emp = existingEmployee.get();
            emp.setName(employee.getName());
            emp.setSalary(employee.getSalary());

            return employeeRepository.save(emp); // Thực hiện update
        } else {
            throw new RuntimeException("Employee with ID " + employee.getId() + " not found for update.");
        }
    }
}