
package com.shopsphere.core.model;

import java.math.BigDecimal;

public class OrderItem {

    private Product product;
    private int qty;
    private BigDecimal unitPrice;

    // Constructor
    public OrderItem(Product product, int qty) {
        this.product = product;
        this.qty = qty;

        // Capture product price at the time of order creation
        this.unitPrice = product.getPrice();
    }

    // Getters
    public Product getProduct() {
        return product;
    }

    public int getQty() {
        return qty;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    // Calculate subtotal
    public BigDecimal subtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(qty));
    }

    @Override
    public String toString() {
        return "OrderItem{" +
                "product=" + product.getName() +
                ", qty=" + qty +
                ", unitPrice=" + unitPrice +
                ", subtotal=" + subtotal() +
                '}';
    }
}
