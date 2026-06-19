package com.ecom.Product_service.model;

import com.ecom.Product_service.config.IdGenerator;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    @Id
    private String productId;
    private String name;
    private String description;
    private Double price;
    private Integer stockQuantity;
    private Boolean inStock;
    private LocalDateTime createAt;
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @PrePersist
    @PreUpdate
    public void updateStockStatus(){
        this.inStock = this.stockQuantity != null && this.stockQuantity > 0;
        if(createAt == null ) createAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if (this.productId == null) {
            this.productId = "pro-" + String.format("%05d", IdGenerator.getNextProductId());
        }

    }


}
