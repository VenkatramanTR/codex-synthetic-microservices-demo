package com.example.customer.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "CUSTOMER_PREFERENCES")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerPreference {

    @Id
    @Column(name = "customer_id")
    private Long customerId;

    private Boolean marketingOptIn;
    private Boolean smsOptIn;
    private Boolean pushNotifications;
}
