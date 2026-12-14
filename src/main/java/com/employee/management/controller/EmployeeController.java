package com.employee.management.controller;

import com.employee.management.entity.Employee;
import com.employee.management.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Display employee list
    @GetMapping
    public String listEmployees(Model model) {
        model.addAttribute("employees",
                employeeService.getAllEmployees());

        return "employee/employee-list";
    }

    // Open Add Employee page
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());

        return "employee/add-employee";
    }

    @PostMapping("/save")
    public String saveEmployee(
            @ModelAttribute("employee") Employee employee,
            RedirectAttributes redirectAttributes) {

        if (employee.getId() == null) {
            employeeService.saveEmployee(employee);
        } else {
            employeeService.updateEmployee(employee.getId(), employee);
        }

        redirectAttributes.addFlashAttribute(
                "successMessage", "Employee saved successfully!");

        return "redirect:/employees";
    }

    // Open Edit Employee page
    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable Long id,
            Model model) {

        Employee employee = employeeService.getEmployeeById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        model.addAttribute("employee", employee);

        return "employee/add-employee";
    }

    // Delete Employee
    @PostMapping("/delete/{id}")
    public String deleteEmployee(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        employeeService.deleteEmployee(id);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Employee deleted successfully!");

        return "redirect:/employees";
    }

    // Search Employee
    @GetMapping("/search")
    public String searchEmployees(
            @RequestParam String name,
            Model model) {

        model.addAttribute("employees",
                employeeService.searchEmployees(name));

        return "employee/employee-list";
    }
}