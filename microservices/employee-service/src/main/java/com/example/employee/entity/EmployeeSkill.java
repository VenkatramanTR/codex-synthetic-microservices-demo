package com.example.employee.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "EMPLOYEE_SKILLS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeSkill {

    @EmbeddedId
    private EmployeeSkillId id;

    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EmployeeSkillId {
        @Column(name = "employee_id")
        private Long employeeId;

        @Column(name = "skill_id")
        private Long skillId;
    }
}
