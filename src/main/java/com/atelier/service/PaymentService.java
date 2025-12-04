package com.atelier.service;

import com.atelier.model.Order;

import java.util.Locale;

public class PaymentService {

    public boolean processPayment(Order order, String paymentMethod) {
        if (order == null || paymentMethod == null) {
            throw new IllegalArgumentException("Order and payment method cannot be null");
        }

        if ("CASH".equals(paymentMethod) || "CARD".equals(paymentMethod) ||
                "ONLINE".equals(paymentMethod)) {
            order.setStatus("PAID");
            return true;
        }

        return false;
    }

    public double calculateTax(double amount, double taxRate) {
        if (taxRate < 0 || taxRate > 100) {
            throw new IllegalArgumentException("Tax rate must be between 0 and 100");
        }
        return amount * (taxRate / 100);
    }

    public String generateReceipt(Order order, String paymentMethod) {
        if (order == null) {
            return null;
        }
        // Використовуємо Locale.US для гарантії форматування з крапкою
        return String.format(Locale.US, "Receipt for Order #%d, Amount: %.2f, Payment Method: %s",
                order.getId(), order.getCost(), paymentMethod);
    }
}