package com.test.ui;

import java.util.Scanner;

import com.test.model.Property;
import com.test.service.PropertyService;
import com.test.validator.InputValidator;

public class PropertyUI {

    Scanner sc = new Scanner(System.in);
    public PropertyService service = new PropertyService();
    InputValidator validator = new InputValidator();

    public void menu() {

        while (true) {

            System.out.println("\n1. ADD PROPERTY DETAILS");
            System.out.println("2. CALCULATE PROPERTY TAX");
            System.out.println("3. DISPLAY ALL PROPERTIES");
            System.out.println("4. BACK TO MAIN MENU");

            // MENU VALIDATION
            if (!sc.hasNextInt()) {
                System.out.println("Please enter a numeric choice!");
                sc.next(); 
                continue;
            }
            int ch = sc.nextInt();

            switch (ch) {
                case 1: addProperty(); break;
                case 2: calcPropertyTax(); break;
                case 3: displayAll(); break;
                case 4: return;
                default: System.out.println("Invalid option!");
            }
        }
    }

    public void addProperty() {

        System.out.println("\nENTER THE PROPERTY DETAILS -");

        // BASE VALUE VALIDATION
        System.out.print("ENTER THE BASE VALUE OF LAND - ");
        while (!sc.hasNextDouble()) {
            System.out.println("Invalid! Enter a positive number.");
            sc.next();
        }
        double base = sc.nextDouble();
        if (!validator.isPositive(base)) {
            System.out.println("Base value must be positive!");
            return;
        }

        // AREA VALIDATION
        System.out.print("ENTER THE BUILT-UP AREA OF LAND - ");
        while (!sc.hasNextInt()) {
            System.out.println("Invalid! Area must be a number.");
            sc.next();
        }
        int area = sc.nextInt();
        if (!validator.isPositiveInt(area)) {
            System.out.println("Area must be positive!");
            return;
        }

        // AGE VALIDATION
        System.out.print("ENTER THE AGE OF LAND IN YEARS - ");
        while (!sc.hasNextInt()) {
            System.out.println("Invalid! Age must be a number.");
            sc.next();
        }
        int age = sc.nextInt();
        if (!validator.isPositiveInt(age)) {
            System.out.println("Age must be positive!");
            return;
        }

        // CITY VALIDATION
        System.out.print("IS THE LAND LOCATED IN CITY? (Y/N) - ");
        char inCity = sc.next().toUpperCase().charAt(0);
        if (!validator.isYesNo(inCity)) {
            System.out.println("Invalid! Enter only Y or N.");
            return;
        }

        // ADD & SAVE PROPERTY
        int id = service.getAll().size() + 1;
        Property p = new Property(id, base, area, age, inCity);
        service.addProperty(p);

        System.out.println("Property Added Successfully.");
    }

    public void calcPropertyTax() {

        if (service.getAll().isEmpty()) {
            System.out.println("No properties available!");
            return;
        }

        displayAll();

        System.out.print("ENTER THE PROPERTY ID TO CALCULATE THE TAX - ");
        while (!sc.hasNextInt()) {
            System.out.println("Invalid! Enter a valid ID.");
            sc.next();
        }
        int id = sc.nextInt();

        Property p = service.findById(id);

        if (p == null) {
            System.out.println("Invalid Property ID!");
            return;
        }

        double t = service.calculateTax(p);
        System.out.printf("PROPERTY TAX FOR ID %d: %.2f\n", id, t);
    }

    public void displayAll() {

        System.out.println("\n---------------------------------------------------------------------");
        System.out.printf("%-5s %-15s %-15s %-12s %-10s %-15s\n",
                "ID", "BUILT-UP AREA", "BASE PRICE", "AGE(YEARS)", "IN CITY", "PROPERTY TAX");
        System.out.println("---------------------------------------------------------------------");

        for (Property p : service.getAll()) {
            System.out.printf("%-5d %-15d %-15.2f %-12d %-10c %-15.2f\n",
                    p.getId(),
                    p.getBuiltUpArea(),
                    p.getBasePrice(),
                    p.getAge(),
                    p.getInCity(),
                    p.getTax());
        }

        System.out.println("---------------------------------------------------------------------");
    }
}
