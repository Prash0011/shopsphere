package com.shopsphere.core.util;

import com.shopsphere.core.model.Product;
import java.util.Comparator;
import java.util.List;

public class SortUtils {

    public static <T extends Product> void sortByPrice(List<T> list) {
        // list.sort(Comparator.comparing(Product::getPrice));
    }
}