package com.test.model;
//vehicle

public class Vehicle {
    private String regNo;
    private String brand;
    private int maxVelocity;
    private int seats;
    private int type;
    private double purchaseCost;
    private double tax;

    public Vehicle(String regNo, String brand, int maxVelocity, int seats, int type, double purchaseCost) {
        this.regNo = regNo;
        this.brand = brand;
        this.maxVelocity = maxVelocity;
        this.seats = seats;
        this.type = type;
        this.purchaseCost = purchaseCost;
        this.tax = 0;
    }

    public String getRegNo() { return regNo; }
    public String getBrand() { return brand; }
    public int getMaxVelocity() { return maxVelocity; }
    public int getSeats() { return seats; }
    public int getType() { return type; }
    public double getPurchaseCost() { return purchaseCost; }

    public double getTax() { return tax; }
    public void setTax(double tax) { this.tax = tax; }
}
