package com.example.employee.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "EMPLOYEE_ROLES")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeRole {

    @EmbeddedId
    private EmployeeRoleId id;

    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EmployeeRoleId {
        @Column(name = "employee_id")
        private Long employeeId;

        @Column(name = "role_id")
        private Long roleId;
    }
}
