package com.example.employee.repository;

import com.example.employee.entity.EmployeeSkill;
import com.example.employee.entity.EmployeeSkill.EmployeeSkillId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeSkillRepository extends JpaRepository<EmployeeSkill, EmployeeSkillId> {
}
