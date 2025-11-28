package com.test.service;



import java.util.ArrayList;

import com.test.model.Vehicle;

//service
public class VehicleService {

    ArrayList<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
    }

    public ArrayList<Vehicle> getAll() {
        return vehicles;
    }

    public Vehicle findByReg(String reg) {
        for (Vehicle v : vehicles)
            if (v.getRegNo().equals(reg))
                return v;
        return null;
    }

    public double calculateTax(Vehicle v) {
        double tax = 0;

        if (v.getMaxVelocity() >= 200)
            tax = v.getPurchaseCost() * 0.24;
        else
            tax = v.getPurchaseCost() * 0.12;

        v.setTax(tax);
        return tax;
    }

    public double getTotalVehicleTax() {
        double sum = 0;
        for (Vehicle v : vehicles)
            sum += v.getTax();
        return sum;
    }
}
