package com.atelier.service;

import com.atelier.model.Order;
import com.atelier.model.Client;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private List<Order> orders;

    public OrderService() {
        this.orders = new ArrayList<>();
    }

    public void addOrder(Order order) {
        if (order != null) {
            orders.add(order);
        }
    }

    public Order findOrderById(int id) {
        for (Order order : orders) {
            if (order.getId() == id) {
                return order;
            }
        }
        return null;
    }

    public List<Order> getClientOrders(Client client) {
        List<Order> clientOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.getClient().equals(client)) {
                clientOrders.add(order);
            }
        }
        return clientOrders;
    }

    public int getOrderCount() {
        return orders.size();
    }

    public double calculateTotalRevenue() {
        double total = 0;
        for (Order order : orders) {
            if (order.isCompleted()) {
                total += order.getCost();
            }
        }
        return total;
    }
}