
package com.shopsphere.core.model;

import com.shopsphere.common.Identifiable;
import java.math.BigDecimal;
import java.util.Objects;

public class Product implements Identifiable<Long> {

    private Long id;
    private String sku;
    private String name;
    private BigDecimal price;
    private int stock;
    private Category category;

    // Constructor
    public Product(Long id, String sku, String name,
                   BigDecimal price, int stock, Category category) {
        this.id = id;
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    // Getters
    @Override
    public Long getId() {
        return id;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public Category getCategory() {
        return category;
    }

    // Equals based on SKU
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;

        Product other = (Product) o;
        return Objects.equals(sku, other.sku);
    }

    // HashCode based on SKU
    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }

    // ToString
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", sku='" + sku + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                ", category=" + category +
                '}';
    }
}
