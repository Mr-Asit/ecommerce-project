package com.micro.Inventory_service.Inventory_service.model;

import jakarta.persistence.*;


@Entity
@Table(name="inventory")
public class Inventory {


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSku_code() {
        return skuCode;
    }

    public void setSku_code(String sku_code) {
        this.skuCode = sku_code;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="skuCode")
    private String skuCode;
    private Integer quantity;
}
