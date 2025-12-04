package com.atelier.service;

import com.atelier.model.Order;
import com.atelier.model.Client;
import org.junit.*;
import static org.junit.Assert.*;

public class PaymentServiceTest {
    private PaymentService paymentService;
    private Order order;
    private Client client;

    @Before
    public void setUp() {
        paymentService = new PaymentService();
        client = new Client(1, "John Doe", "john@example.com", "+380501234567");
        order = new Order(101, client, "Wedding dress", 1500.0, "2024-12-31");
    }

    @Test
    public void testPaymentProcessing() {
        boolean result = paymentService.processPayment(order, "CASH");

        assertTrue("Payment should be processed successfully", result);
        assertEquals("Order status should be PAID", "PAID", order.getStatus());
    }

    @Test
    public void testInvalidPaymentMethod() {
        boolean result = paymentService.processPayment(order, "INVALID");

        assertFalse("Invalid payment method should fail", result);
        assertNotSame("Order status should not change", "PAID", order.getStatus());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullPayment() {
        paymentService.processPayment(null, "CASH");
    }

    @Test
    public void testTaxCalculation() {
        double tax = paymentService.calculateTax(1000.0, 20.0);
        assertEquals("Tax should be calculated correctly", 200.0, tax, 0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidTaxRate() {
        paymentService.calculateTax(1000.0, 150.0);
    }

    @Test
    public void testReceiptGeneration() {
        String receipt = paymentService.generateReceipt(order, "CARD");

        assertNotNull("Receipt should be generated", receipt);
        // Розділимо перевірки для більшої надійності
        assertTrue("Receipt should contain order ID", receipt.contains("Order #101"));
        assertTrue("Receipt should contain order cost", receipt.contains("1500.00"));
        assertTrue("Receipt should contain payment method", receipt.contains("CARD"));
    }

    @Test
    public void testReceiptExactFormat() {
        String receipt = paymentService.generateReceipt(order, "CARD");

        // Перевірка точного формату
        String expected = "Receipt for Order #101, Amount: 1500.00, Payment Method: CARD";
        assertEquals("Receipt should match expected format", expected, receipt);
    }

    @Test
    public void testNullReceipt() {
        String receipt = paymentService.generateReceipt(null, "CASH");
        assertNull("Receipt for null order should be null", receipt);
    }
}