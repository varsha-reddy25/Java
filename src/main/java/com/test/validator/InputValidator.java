package com.test.validator;

public class InputValidator {

    public boolean isPositive(double v) {
        return v > 0;
    }

    public boolean isPositiveInt(int v) {
        return v > 0;
    }

    public boolean isYesNo(char c) {
        c = Character.toUpperCase(c);
        return c == 'Y' || c == 'N';
    }

    // Vehicle type (1 = Petrol, 2 = Diesel, 3 = CNG/LPG)
    public boolean isVehicleType(int t) {
        return t >= 1 && t <= 3;
    }

    // 4-digit numeric registration number, not 0000
    public boolean isValidReg(String reg) {
        return reg.matches("[0-9]{4}") && !reg.equals("0000");
    }

    public boolean isValidCost(double cost) {
        return cost >= 50000 && cost <= 1000000;
    }

    public boolean isValidVelocity(int v) {
        return v >= 120 && v <= 300;
    }

    public boolean isValidCapacity(int c) {
        return c >= 2 && c <= 50;
    }

    public boolean isValidSeats(int s) {
        return s >= 2 && s <= 50;
    }

    // ✔ BRAND VALIDATOR (important)
    public boolean isValidBrand(String brand) {
        return brand != null && brand.matches("[A-Za-z\\s\\-]+");
    }
}
