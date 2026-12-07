package com.shopsphere.common;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class OrderStatusTest {
    @Test
    void newCanMoveToPaid() {
        assertTrue(OrderStatus.NEW.canMoveTo(OrderStatus.PAID));
    }
}