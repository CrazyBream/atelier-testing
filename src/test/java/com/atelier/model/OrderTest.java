package com.atelier.model;

import org.junit.*;
import static org.junit.Assert.*;

public class OrderTest {
    private Client client;
    private Order order;

    @BeforeClass
    public static void setUpClass() {
        System.out.println("Starting Order tests...");
    }

    @AfterClass
    public static void tearDownClass() {
        System.out.println("Order tests completed.");
    }

    @Before
    public void setUp() {
        client = new Client(1, "John Doe", "john@example.com", "+380501234567");
        order = new Order(101, client, "Wedding dress", 1500.0, "2024-12-31");
    }

    @Test
    public void testOrderCreation() {
        assertNotNull("Order should be created", order);
        assertEquals("Order ID should match", 101, order.getId());
        assertEquals("Client should match", client, order.getClient());
        assertEquals("Initial status should be NEW", "NEW", order.getStatus());
    }

    @Test
    public void testOrderStatus() {
        assertFalse("New order should not be completed", order.isCompleted());

        order.setStatus("COMPLETED");
        assertTrue("Completed order should return true", order.isCompleted());
    }

    @Test
    public void testOrderDiscount() {
        double originalCost = order.getCost();
        order.applyDiscount(10);

        assertNotSame("Cost should change after discount", originalCost, order.getCost());
        assertEquals("10% discount should be applied correctly",
                1350.0, order.getCost(), 0.01);
    }

    @Test
    public void testOrderInfo() {
        String info = order.getOrderInfo();
        assertNotNull("Order info should not be null", info);
        assertTrue("Order info should contain description", info.contains("Wedding dress"));
        assertTrue("Order info should contain cost", info.contains("1500.00"));
        assertTrue("Order info should contain status", info.contains("NEW"));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidDiscountNegative() {
        order.applyDiscount(-5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidDiscountTooHigh() {
        order.applyDiscount(150);
    }

    @Test
    public void testValidDiscountBoundaries() {
        // Тестуємо граничні значення
        order.applyDiscount(0);   // 0% - має працювати
        order.applyDiscount(100); // 100% - має працювати
        assertEquals("100% discount should make cost 0", 0.0, order.getCost(), 0.01);
    }
}