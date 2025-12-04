package com.atelier.model;

import org.junit.*;
import static org.junit.Assert.*;

public class MaterialTest {
    private Material material;

    @Before
    public void setUp() {
        material = new Material(1, "Silk", 100, "meters", 50.0);
    }

    @Test
    public void testMaterialCreation() {
        assertNotNull("Material should be created", material);
        assertEquals("Name should match", "Silk", material.getName());
        assertEquals("Quantity should match", 100, material.getQuantity());
    }

    @Test
    public void testMaterialOperations() {
        material.addQuantity(50);
        assertEquals("Quantity should increase", 150, material.getQuantity());

        boolean used = material.useMaterial(30);
        assertTrue("Material should be used successfully", used);
        assertEquals("Quantity should decrease", 120, material.getQuantity());
    }

    @Test
    public void testInsufficientMaterial() {
        boolean used = material.useMaterial(150);
        assertFalse("Should not use more material than available", used);
        assertEquals("Quantity should remain unchanged", 100, material.getQuantity());
    }

    @Test
    public void testCostCalculation() {
        double totalCost = material.getTotalCost();
        assertEquals("Total cost should be calculated correctly",
                5000.0, totalCost, 0.01);
    }

    @Test
    public void testLowStock() {
        Material lowStockMaterial = new Material(2, "Cotton", 5, "meters", 10.0);
        assertTrue("Material with low quantity should be low stock",
                lowStockMaterial.isLowStock());

        assertFalse("Material with sufficient quantity should not be low stock",
                material.isLowStock());
    }

    @Test
    public void testMaterialNotSame() {
        Material anotherMaterial = new Material(2, "Cotton", 50, "meters", 20.0);
        assertNotSame("Different materials should not be the same",
                material, anotherMaterial);
    }
}