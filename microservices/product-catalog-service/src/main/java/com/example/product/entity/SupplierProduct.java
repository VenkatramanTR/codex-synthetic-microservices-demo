package com.example.product.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "SUPPLIER_PRODUCTS")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SupplierProduct {

    @EmbeddedId
    private SupplierProductKey id;

    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SupplierProductKey {

        @Column(name = "supplier_id")
        private Long supplierId;

        @Column(name = "product_id")
        private Long productId;
    }
}
