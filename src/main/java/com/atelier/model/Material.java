package com.atelier.model;

public class Material {
    private int id;
    private String name;
    private int quantity;
    private String unit;
    private double pricePerUnit;

    public Material(int id, String name, int quantity, String unit, double pricePerUnit) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
        this.pricePerUnit = pricePerUnit;
    }

    // Геттери
    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public String getUnit() { return unit; }
    public double getPricePerUnit() { return pricePerUnit; }

    // Методи для роботи з кількістю
    public void addQuantity(int amount) {
        if (amount > 0) {
            this.quantity += amount;
        }
    }

    public boolean useMaterial(int amount) {
        if (amount > 0 && this.quantity >= amount) {
            this.quantity -= amount;
            return true;
        }
        return false;
    }

    public double getTotalCost() {
        return quantity * pricePerUnit;
    }

    public boolean isLowStock() {
        return quantity < 10;
    }
}