package com.example.product.repository;

import com.example.product.entity.ProductCategoryMap;
import com.example.product.entity.ProductCategoryMap.ProductCategoryKey;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductCategoryMapRepository extends JpaRepository<ProductCategoryMap, ProductCategoryKey> {
}
