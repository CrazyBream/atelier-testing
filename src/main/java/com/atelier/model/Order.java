package com.atelier.model;

import java.util.Locale;

public class Order {
    private int id;
    private Client client;
    private String description;
    private double cost;
    private String status;
    private String deadline;

    public Order(int id, Client client, String description, double cost, String deadline) {
        this.id = id;
        this.client = client;
        this.description = description;
        this.cost = cost;
        this.status = "NEW";
        this.deadline = deadline;
    }

    // Геттери
    public int getId() { return id; }
    public Client getClient() { return client; }
    public String getDescription() { return description; }
    public double getCost() { return cost; }
    public String getStatus() { return status; }
    public String getDeadline() { return deadline; }

    // Методи для роботи зі статусом
    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isCompleted() {
        return "COMPLETED".equals(status);
    }

    public void applyDiscount(double discount) {
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        this.cost = this.cost * (1 - discount/100);
    }

    public String getOrderInfo() {
        // Додаємо Locale.US першим аргументом
        return String.format(Locale.US, "Order #%d: %s, Cost: %.2f, Status: %s",
                id, description, cost, status);
    }
}