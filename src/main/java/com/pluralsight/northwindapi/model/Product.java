package com.pluralsight.northwindapi.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

    @Entity
    @Table(name = "products")
    public class Product {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "ProductID")
        private Integer productId;

        @Column(name = "ProductName")
        private String productName;

        @Column(name = "CategoryID")
        private Integer categoryId;

        @Column(name = "UnitPrice")
        private BigDecimal unitPrice;

        @Column(name = "UnitsInStock")
        private Integer unitsInStock;

    public Product() {
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public int getUnitsInStock() {
        return unitsInStock;
    }

    public void setUnitsInStock(int unitsInStock) {
        this.unitsInStock = unitsInStock;
    }

    public Integer getCategoryId() {
            return categoryId;
        }

    public void setCategoryId(Integer categoryId) {
            this.categoryId = categoryId;
        }
}




