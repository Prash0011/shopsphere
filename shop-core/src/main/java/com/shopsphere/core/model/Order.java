
package com.shopsphere.core.model;

import com.shopsphere.common.Identifiable;
import com.shopsphere.common.OrderStatus;
import com.shopsphere.common.PaymentMode;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order implements Identifiable<Long> {

    private Long id;
    private Customer customer;
    private List<OrderItem> items;
    private OrderStatus status;
    private PaymentMode paymentMode;

    // Constructor
    public Order(Long id, Customer customer, PaymentMode paymentMode) {
        this.id = id;
        this.customer = customer;
        this.paymentMode = paymentMode;
        this.items = new ArrayList<>();
        this.status = OrderStatus.NEW;
    }

    // Getters
    @Override
    public Long getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

    // Add item to order
    public void addItem(OrderItem item) {
        items.add(item);
    }

    // Calculate total order amount
    public BigDecimal getTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem item : items) {
            total = total.add(item.subtotal());
        }

        return total;
    }

    // Change order status
    public void changeStatus(OrderStatus next) {

        if (!status.canMoveTo(next)) {
            throw new IllegalStateException(
                "Invalid order status transition: "
                + status + " -> " + next
            );
        }

        status = next;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customer=" + customer.getName() +
                ", items=" + items +
                ", status=" + status +
                ", paymentMode=" + paymentMode +
                ", total=" + getTotal() +
                '}';
    }
}
