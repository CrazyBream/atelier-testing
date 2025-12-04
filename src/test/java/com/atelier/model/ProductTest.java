package com.atelier.model;

import org.junit.*;
import static org.junit.Assert.*;

public class ProductTest {
    private Product product;

    @Before
    public void setUp() {
        product = new Product(1, "Dress", "M", "Silk");
    }

    @Test
    public void testProductCreation() {
        assertNotNull("Product should be created", product);
        assertEquals("Type should match", "Dress", product.getType());
        assertEquals("Initial quality status should be PENDING",
                "PENDING", product.getQualityStatus());
    }

    @Test
    public void testQualityControl() {
        assertFalse("New product should not be approved", product.isQualityApproved());

        product.approveQuality();
        assertTrue("Product should be approved after quality check",
                product.isQualityApproved());

        product.rejectQuality();
        assertEquals("Product should be rejected", "REJECTED", product.getQualityStatus());
    }

    @Test
    public void testSizeValidation() {
        product.setSize("L");
        assertEquals("Valid size should be set", "L", product.getSize());

        // Invalid size should not change current size
        product.setSize("XXL");
        assertEquals("Invalid size should not change current size", "L", product.getSize());
    }

    @Test
    public void testProductNotNull() {
        assertNotNull("Product should not be null", product);
    }
}