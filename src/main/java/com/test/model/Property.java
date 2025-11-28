package com.test.model;


//property
public class Property {
    private int id;
    private double basePrice;
    private int builtUpArea;
    private int age;
    private char inCity;
    private double tax;

    public Property(int id, double basePrice, int builtUpArea, int age, char inCity) {
        this.id = id;
        this.basePrice = basePrice;
        this.builtUpArea = builtUpArea;
        this.age = age;
        this.inCity = inCity;
        this.tax = 0;
    }

    public int getId() { return id; }
    public double getBasePrice() { return basePrice; }
    public int getBuiltUpArea() { return builtUpArea; }
    public int getAge() { return age; }
    public char getInCity() { return inCity; }

    public double getTax() { return tax; }
    public void setTax(double tax) { this.tax = tax; }
}
