package com.example.employee.repository;

import com.example.employee.entity.EmployeeRole;
import com.example.employee.entity.EmployeeRole.EmployeeRoleId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRoleRepository extends JpaRepository<EmployeeRole, EmployeeRoleId> {
}
