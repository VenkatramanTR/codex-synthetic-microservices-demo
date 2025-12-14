package com.example.customer.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "LOYALTY_POINTS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoyaltyPoint {

    @Id
    @Column(name = "customer_id")
    private Long customerId;

    private Integer points;
}
