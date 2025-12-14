package com.example.product.repository;

import com.example.product.entity.SupplierProduct;
import com.example.product.entity.SupplierProduct.SupplierProductKey;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierProductRepository extends JpaRepository<SupplierProduct, SupplierProductKey> {
}
