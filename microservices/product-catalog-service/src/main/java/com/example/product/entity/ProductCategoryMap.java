package com.example.product.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "PRODUCT_CATEGORY_MAP")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductCategoryMap {

    @EmbeddedId
    private ProductCategoryKey id;

    @Embeddable
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProductCategoryKey {
        @Column(name = "product_id")
        private Long productId;

        @Column(name = "category_id")
        private Long categoryId;
    }
}
