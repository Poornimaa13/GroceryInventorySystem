package com.grocery.model;

public class Product {

    private int productId;
    private String name;
    private double price;
    private int quantity;
    private int lowStockLevel;

    public Product() {}

    public Product(String name, double price, int quantity, int lowStockLevel) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.lowStockLevel = lowStockLevel;
    }

    public int getProductId() { return productId; }

    public void setProductId(int productId) { this.productId = productId; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }

    public void setPrice(double price) { this.price = price; }

    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    public int getLowStockLevel() { return lowStockLevel; }

    public void setLowStockLevel(int lowStockLevel) { this.lowStockLevel = lowStockLevel; }
}