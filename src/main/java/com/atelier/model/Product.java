package com.atelier.model;

public class Product {
    private int id;
    private String type;
    private String size;
    private String material;
    private String qualityStatus;

    public Product(int id, String type, String size, String material) {
        this.id = id;
        this.type = type;
        this.size = size;
        this.material = material;
        this.qualityStatus = "PENDING";
    }

    // Геттери
    public int getId() { return id; }
    public String getType() { return type; }
    public String getSize() { return size; }
    public String getMaterial() { return material; }
    public String getQualityStatus() { return qualityStatus; }

    // Методи для контролю якості
    public void approveQuality() {
        this.qualityStatus = "APPROVED";
    }

    public void rejectQuality() {
        this.qualityStatus = "REJECTED";
    }

    public boolean isQualityApproved() {
        return "APPROVED".equals(qualityStatus);
    }

    public void setSize(String size) {
        if (size != null && (size.equals("S") || size.equals("M") ||
                size.equals("L") || size.equals("XL"))) {
            this.size = size;
        }
    }
}