package com.cfs.BOOTproject.repo;

import com.cfs.BOOTproject.entity.Employees;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeesRepo extends JpaRepository<Employees, Long> {
    List<Employees> findByDepartment(String department);
    List<Employees> findByNameContaining(String name);
}
