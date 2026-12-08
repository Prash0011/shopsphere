package com.shopsphere.core.util;

import com.shopsphere.core.model.Product;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SortUtilsTest {

    @Test
    void sortsProductsByPriceLowToHigh() {
        List<Product> list = new ArrayList<>();
        list.add(new Product(1L, "A", "Expensive", new BigDecimal("300"), 1, null));
        list.add(new Product(2L, "B", "Cheap", new BigDecimal("10"), 1, null));
        list.add(new Product(3L, "C", "Middle", new BigDecimal("50"), 1, null));

        SortUtils.sortByPrice(list);

        // TODO: assert the names in order: Cheap, Middle, Expensive
        // e.g. assertEquals("Cheap", list.get(0).getName());
    }
}