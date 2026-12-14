package com.employee.management.controller;

import com.employee.management.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final EmployeeService employeeService;

    public DashboardController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {

        var employees = employeeService.getAllEmployees();

        long totalEmployees = employees.size();

        long activeEmployees = employees.stream()
                .filter(e -> "ACTIVE".equalsIgnoreCase(e.getStatus()))
                .count();

        long inactiveEmployees = employees.stream()
                .filter(e -> "INACTIVE".equalsIgnoreCase(e.getStatus()))
                .count();

        model.addAttribute("totalEmployees", totalEmployees);
        model.addAttribute("activeEmployees", activeEmployees);
        model.addAttribute("inactiveEmployees", inactiveEmployees);

        return "dashboard";
    }
}