package com.test.service;



import java.util.ArrayList;

import com.test.model.Property;
//service

public class PropertyService {

    ArrayList<Property> properties = new ArrayList<>();

    public void addProperty(Property p) {
        properties.add(p);
    }

    public ArrayList<Property> getAll() {
        return properties;
    }

    public Property findById(int id) {
        for (Property p : properties) {
            if (p.getId() == id)
                return p;
        }
        return null;
    }

    public double calculateTax(Property p) {
        double tax = p.getBasePrice() * p.getBuiltUpArea();

        if (p.getInCity() == 'Y')
            tax += 300000;

        switch (p.getAge()) {
            case 1: tax -= 50000; break;
            case 2: tax -= 30000; break;
            case 3: tax -= 20000; break;
        }

        p.setTax(tax);
        return tax;
    }

    public double getTotalPropertyTax() {
        double sum = 0;
        for (Property p : properties)
            sum += p.getTax();
        return sum;
    }
}
