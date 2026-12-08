
package com.shopsphere.core.model;

import com.shopsphere.common.OrderStatus;
import com.shopsphere.common.PaymentMode;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void shouldCalculateCorrectOrderTotal() {

        Customer customer = new Customer(
            1L, "Prashant", "prashant@gmail.com"
        );

        Product product1 = new Product(
            1L, "SKU101", "Keyboard",
            new BigDecimal("100.00"), 10, null
        );

        Product product2 = new Product(
            2L, "SKU102", "Mouse",
            new BigDecimal("50.50"), 20, null
        );

        Order order = new Order(
            1L, customer, PaymentMode.COD
        );

        order.addItem(new OrderItem(product1, 2));
        order.addItem(new OrderItem(product2, 1));

        assertEquals(
            new BigDecimal("250.50"),
            order.getTotal()
        );
    }

    @Test
    void newOrderShouldHaveNewStatus() {

        Customer customer = new Customer(
            1L, "Prashant", "prashant@gmail.com"
        );

        Order order = new Order(
            1L, customer, PaymentMode.COD
        );

        assertEquals(OrderStatus.NEW, order.getStatus());
    }

    @Test
    void shouldChangeStatusToPaid() {

        Customer customer = new Customer(
            1L, "Prashant", "prashant@gmail.com"
        );

        Order order = new Order(
            1L, customer, PaymentMode.COD
        );

        order.changeStatus(OrderStatus.PAID);

        assertEquals(OrderStatus.PAID, order.getStatus());
    }

    @Test
    void shouldThrowExceptionForInvalidStatusTransition() {

        Customer customer = new Customer(
            1L, "Prashant", "prashant@gmail.com"
        );

        Order order = new Order(
            1L, customer, PaymentMode.COD
        );

        assertThrows(
            IllegalStateException.class,
            () -> order.changeStatus(OrderStatus.DELIVERED)
        );
    }

    @Test
    void productsWithSameSkuShouldBeEqual() {

        Product product1 = new Product(
            1L, "SKU101", "Keyboard",
            new BigDecimal("100.00"), 10, null
        );

        Product product2 = new Product(
            2L, "SKU101", "Gaming Keyboard",
            new BigDecimal("150.00"), 5, null
        );

        assertEquals(product1, product2);
    }
}
