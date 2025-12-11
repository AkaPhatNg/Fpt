package com.example.fpt.controller;

import com.example.fpt.model.Employee;
import com.example.fpt.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EmployeeWebController {

    // Constructor Injection (Thay thế @Autowired trên field)
    private final EmployeeService employeeService;

    public EmployeeWebController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    /**
     * Hiển thị trang chủ, danh sách nhân viên và form thêm mới
     * URL: http://localhost:8080/
     */
    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("listEmployees", employeeService.getEmployees());
        model.addAttribute("employee", new Employee()); // Đối tượng rỗng cho form
        return "index";
    }

    /**
     * Xử lý Thêm mới (khi ID null/0) hoặc Cập nhật (khi có ID)
     */
    @PostMapping("/saveEmployee")
    public String saveEmployee(@ModelAttribute("employee") Employee employee) {

        // Logic đơn giản: Nếu có ID, update. Nếu không, add.
        if (employee.getId() == null || employee.getId() == 0) {
            employeeService.addEmployee(employee);
        } else {
            employeeService.updateEmployee(employee);
        }

        return "redirect:/"; // Chuyển hướng về trang chủ
    }

    /**
     * Hiển thị form với dữ liệu cũ khi người dùng click "Sửa"
     * URL: /showFormForUpdate/{id}
     */
    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") long id, Model model) {
        try {
            // SỬA LỖI: Sử dụng phương thức getEmployeeById chuẩn
            Employee employee = employeeService.getEmployeeById(id);

            // Đặt đối tượng nhân viên (có dữ liệu cũ) vào Model
            model.addAttribute("employee", employee);

            // Vẫn hiển thị danh sách để người dùng xem
            model.addAttribute("listEmployees", employeeService.getEmployees());

            return "index";

        } catch (RuntimeException ex) {
            System.err.println("Error finding employee: " + ex.getMessage());
            return "redirect:/";
        }
    }
}