package com.shopsphere.core.repo;

import com.shopsphere.core.model.Category;
import com.shopsphere.core.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryRepositoryTest {

    private InMemoryRepository<Product, Long> repo;

    @BeforeEach
    void setUp() {
        repo = new InMemoryRepository<>();   // fresh, empty repo before each test
    }

    @Test
    void savedProductCanBeFoundById() {
        Product p = new Product(1L, "SKU-1", "Pen", new BigDecimal("10.00"), 5, null);
        repo.save(p);
        assertEquals(Optional.of(p), repo.findById(1L));
    }

    // TODO: missing id -> Optional.empty()
    @Test
    void missingIdReturnsEmpty() {
        assertEquals(Optional.empty(), repo.findById(99L));
    }
    // TODO: findAll returns every saved item
    @Test
    void findAllReturnsEverySavedItem() {
        repo.save(new Product(1L, "SKU-1", "Pen", new BigDecimal("10.00"), 5, null));
        repo.save(new Product(2L, "SKU-2", "Book", new BigDecimal("50.00"), 3, null));
        assertEquals(2, repo.findAll().size());
    }
    // TODO: delete removes the item
    @Test
    void deleteRemovesTheItem() {
        // save a product with id 1, call repo.delete(1L),
        // then assertTrue(repo.findById(1L).isEmpty());
    }
    // TODO: same id twice replaces the first
    @Test
    void savingSameIdTwiceReplacesTheFirst() {
        // save two products that both have id 1L but different names,
        // then assertEquals(1, repo.findAll().size())
        // and assertEquals("second name", repo.findById(1L).get().getName());
    }
}