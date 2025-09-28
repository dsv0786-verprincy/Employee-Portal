package com.cfs.BOOTproject.service;

import com.cfs.BOOTproject.entity.Employees;
import com.cfs.BOOTproject.repo.EmployeesRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeesRepo employeesRepo;

    // Get all employees
    public List<Employees> getEmployees() {
        return employeesRepo.findAll();
    }

    // Get employee by ID
    public Employees getEmployeeById(Long id) {
        return employeesRepo.findById(id).orElse(null);
    }

    // Add new employee
    public Employees addEmployee(Employees emp) {
        return employeesRepo.save(emp);
    }

    // Update employee
    public Employees updateEmployee(Long id, Employees emp) {
        Employees existingEmp = employeesRepo.findById(id).orElse(null);
        if(existingEmp != null) {
            existingEmp.setName(emp.getName());
            existingEmp.setAge(emp.getAge());
            existingEmp.setSalary(emp.getSalary());
            existingEmp.setDepartment(emp.getDepartment());
            existingEmp.setEmail(emp.getEmail());
            existingEmp.setPhone(emp.getPhone());
            return employeesRepo.save(existingEmp);
        }
        return null;
    }

    // Delete employee
    public void deleteEmployee(Long id) {
        employeesRepo.deleteById(id);
    }

    // Search employees by department
    public List<Employees> getEmployeesByDepartment(String dept) {
        return employeesRepo.findByDepartment(dept);
    }

    // Search employees by name
    public List<Employees> searchEmployeesByName(String name) {
        return employeesRepo.findByNameContaining(name);
    }
}
