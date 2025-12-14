package com.example.product.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "SUPPLIERS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "contact_email")
    private String contactEmail;
}
