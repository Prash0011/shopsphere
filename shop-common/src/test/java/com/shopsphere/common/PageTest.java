package com.shopsphere.common;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PageTest {

    @Test
    void twentyFiveItemsAtSizeTenIsThreePages() {
        Page<String> page = new Page<>(List.of("a"), 1, 10, 25);
        assertEquals(3, page.getTotalPages());
    }
}