package by.gstu.project.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    @Test
    void testProductCreation() {
        Product product = new Product(1, "Phone", 500.0, 1);
        assertEquals(1, product.getId());
        assertEquals("Phone", product.getName());
        assertEquals(500.0, product.getPrice());
        assertEquals(1, product.getManufacturerId());
    }
}