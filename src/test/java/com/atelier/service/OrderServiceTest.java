package com.atelier.service;

import com.atelier.model.Order;
import com.atelier.model.Client;
import org.junit.*;
import static org.junit.Assert.*;

public class OrderServiceTest {
    private OrderService orderService;
    private Client client;
    private Order order;

    @Before
    public void setUp() {
        orderService = new OrderService();
        client = new Client(1, "John Doe", "john@example.com", "+380501234567");
        order = new Order(101, client, "Wedding dress", 1500.0, "2024-12-31");
    }

    @After
    public void tearDown() {
        orderService = null;
        client = null;
        order = null;
    }

    @Test
    public void testAddOrder() {
        int initialCount = orderService.getOrderCount();
        orderService.addOrder(order);

        assertEquals("Order count should increase",
                initialCount + 1, orderService.getOrderCount());
    }

    @Test
    public void testFindOrder() {
        orderService.addOrder(order);
        Order found = orderService.findOrderById(101);

        assertNotNull("Order should be found", found);
        assertEquals("Found order should match", order.getId(), found.getId());
    }

    @Test
    public void testClientOrders() {
        orderService.addOrder(order);
        var clientOrders = orderService.getClientOrders(client);

        assertFalse("Client should have orders", clientOrders.isEmpty());
        assertEquals("Should find one order for client", 1, clientOrders.size());
    }

    @Test
    public void testRevenueCalculation() {
        order.setStatus("COMPLETED");
        orderService.addOrder(order);

        double revenue = orderService.calculateTotalRevenue();
        assertEquals("Revenue should match order cost", 1500.0, revenue, 0.01);
    }

    @Test
    public void testOrderNotFound() {
        Order found = orderService.findOrderById(999);
        assertNull("Non-existent order should return null", found);
    }
}