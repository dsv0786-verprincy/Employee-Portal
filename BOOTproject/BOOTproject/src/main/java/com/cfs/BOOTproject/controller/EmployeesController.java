package com.cfs.BOOTproject.controller;

import com.cfs.BOOTproject.entity.Employees;
import com.cfs.BOOTproject.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://127.0.0.1:5500") // allow frontend calls
public class EmployeesController {

    @Autowired
    private EmployeeService employeeService;

    // Get all employees
    @GetMapping
    public List<Employees> getAllEmployees() {
        return employeeService.getEmployees();
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public Employees getEmployee(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    // Add new employee
    @PostMapping
    public Employees addEmployee(@RequestBody Employees emp) {
        return employeeService.addEmployee(emp);
    }

    // Update employee
    @PutMapping("/{id}")
    public Employees updateEmployee(@PathVariable Long id, @RequestBody Employees emp) {
        return employeeService.updateEmployee(id, emp);
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully";
    }

    // Search by department
    @GetMapping("/department/{dept}")
    public List<Employees> getByDepartment(@PathVariable String dept) {
        return employeeService.getEmployeesByDepartment(dept);
    }

    // Search by name
    @GetMapping("/search")
    public List<Employees> searchByName(@RequestParam String name) {
        return employeeService.searchEmployeesByName(name);
    }
}
