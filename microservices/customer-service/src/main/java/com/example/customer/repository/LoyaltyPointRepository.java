package com.example.customer.repository;

import com.example.customer.entity.LoyaltyPoint;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoyaltyPointRepository extends JpaRepository<LoyaltyPoint, Long> {
}
