package com.example.employee.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "SKILLS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
}
