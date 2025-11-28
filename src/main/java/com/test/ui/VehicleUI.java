package com.test.ui;

import java.util.Scanner;
import com.test.model.Vehicle;
import com.test.service.VehicleService;
import com.test.validator.InputValidator;

public class VehicleUI {

    Scanner sc = new Scanner(System.in);
    public VehicleService service = new VehicleService();
    public InputValidator val = new InputValidator();

    // Safe integer input
    private int getSafeInt(String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.next();
            if (s.matches("\\d+")) return Integer.parseInt(s);
            System.out.println("❌ Numbers only! Try again.");
        }
    }

    // Safe double input
    private double getSafeDouble(String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.next();
            if (s.matches("\\d+(\\.\\d+)?")) return Double.parseDouble(s);
            System.out.println("❌ Enter a valid number!");
        }
    }

    // --------------------------- MENU ---------------------------
    public void menu() {

        while (true) {
            System.out.println("\n1. ADD VEHICLE DETAILS");
            System.out.println("2. CALCULATE VEHICLE TAX");
            System.out.println("3. DISPLAY ALL VEHICLES");
            System.out.println("4. BACK TO MAIN MENU");

            int ch = getSafeInt("ENTER CHOICE - ");

            switch (ch) {
                case 1:
                    addVehicle();
                    break;

                case 2:
                    calcVehicleTax();
                    break;

                case 3:
                    displayAll();
                    break;

                case 4:
                    return;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }

    // --------------------------- ADD VEHICLE ---------------------------
    public void addVehicle() {

        // Registration
        String reg;
        do {
            System.out.print("ENTER THE VEHICLE REGISTRATION NUMBER (4 digits) - ");
            reg = sc.next();
            if (!val.isValidReg(reg))
                System.out.println("❌ Invalid! Must be 4 digits & not 0000.");
        } while (!val.isValidReg(reg));

        // Brand
        String brand;
        do {
            System.out.print("ENTER BRAND OF THE VEHICLE - ");
            brand = sc.next();
            if (!val.isValidBrand(brand))
                System.out.println("❌ Only alphabets allowed!");
        } while (!val.isValidBrand(brand));

        // Velocity
        int vel;
        while (true) {
            String input;
            System.out.print("ENTER THE MAXIMUM VELOCITY (120–300) - ");
            input = sc.next();

            if (!input.matches("\\d+")) {
                System.out.println("❌ Numbers only!");
                continue;
            }

            vel = Integer.parseInt(input);
            if (!val.isValidVelocity(vel)) {
                System.out.println("❌ Must be between 120 and 300!");
                continue;
            }
            break;
        }

        // Seats
        int seats;
        while (true) {
            seats = getSafeInt("ENTER SEATING CAPACITY (2–50) - ");
            if (!val.isValidSeats(seats))
                System.out.println("❌ Seats must be 2 to 50.");
            else break;
        }

        // Type
        int type;
        while (true) {
            System.out.println("1.PETROL  2.DIESEL  3.CNG/LPG");
            type = getSafeInt("ENTER VEHICLE TYPE - ");
            if (!val.isVehicleType(type))
                System.out.println("❌ Choose 1, 2, or 3.");
            else break;
        }

        // Cost
        double cost;
        while (true) {
            cost = getSafeDouble("ENTER PURCHASE COST (50000–1000000) - ");
            if (!val.isValidCost(cost))
                System.out.println("❌ Must be 50,000 to 10,00,000!");
            else break;
        }

        // Save
        Vehicle v = new Vehicle(reg, brand, vel, seats, type, cost);
        service.addVehicle(v);

        System.out.println("✅ Vehicle added successfully!");
    }

    // --------------------------- CALCULATE TAX ---------------------------
    public void calcVehicleTax() {
        displayAll();

        System.out.print("ENTER THE REGISTRATION NO TO CALCULATE TAX - ");
        String reg = sc.next();

        Vehicle v = service.findByReg(reg);

        if (v == null) {
            System.out.println("❌ Invalid registration!");
            return;
        }

        double t = service.calculateTax(v);
        System.out.printf("VEHICLE TAX : %.2f\n", t);
    }

    // --------------------------- DISPLAY TABLE ---------------------------
    public void displayAll() {

        System.out.println("\n-------------------------------------------------------------------------------------------");
        System.out.printf("%-12s %-12s %-15s %-10s %-10s %-15s %-12s\n",
                "REGISTRATION", "BRAND", "MAX. VELOCITY", "SEATS", "TYPE", "PURCHASE COST", "VEHICLE TAX");
        System.out.println("-------------------------------------------------------------------------------------------");

        for (Vehicle v : service.getAll()) {
            System.out.printf("%-12s %-12s %-15d %-10d %-10d %-15.2f %-12.2f\n",
                    v.getRegNo(), v.getBrand(), v.getMaxVelocity(),
                    v.getSeats(), v.getType(), v.getPurchaseCost(), v.getTax());
        }
        System.out.println("-------------------------------------------------------------------------------------------");
    }
}
