package com.test.ui;

import java.util.Scanner;

public class MenuUI {

    Scanner sc = new Scanner(System.in);

    public void start() {

        showWelcomeScreen();   // Added clean welcome page

        System.out.print("USERNAME - ");
        String u = sc.nextLine();

        System.out.print("PASSWORD - ");
        String p = sc.nextLine();

        if (!u.equals("admin") || !p.equals("admin123")) {
            System.out.println("Invalid Login!");
            return;
        }

        showMainMenu();
    }

    // ==========================================================
    // WELCOME SCREEN (NEW)
    // ==========================================================
    private void showWelcomeScreen() {

        String border = repeat("-", 50);
        String title = "WELCOME TO TAX CALCULATION APP";

        System.out.println();
        System.out.println(" " + border);
        System.out.println(" |" + center(title, 48) + "|");
        System.out.println(" " + border);
        System.out.println();
        System.out.println(" PLEASE LOGIN TO CONTINUE");
        System.out.println();
    }

    // ==========================================================
    // MAIN MENU (Updated with safe input handling)
    // ==========================================================
    public void showMainMenu() {

        PropertyUI propertyUI = new PropertyUI();
        VehicleUI vehicleUI = new VehicleUI();
        TotalUI totalUI = new TotalUI(propertyUI.service, vehicleUI.service);

        boolean running = true;

        while (running) {
            System.out.println("\n===== TAX MENU =====");
            System.out.println("1. PROPERTY TAX");
            System.out.println("2. VEHICLE TAX");
            System.out.println("3. TOTAL");
            System.out.println("4. EXIT");
            System.out.print("Enter your choice: ");

            String input = sc.nextLine();  // safer than nextInt()

            switch (input) {
                case "1":
                    propertyUI.menu();
                    break;
                case "2":
                    vehicleUI.menu();
                    break;
                case "3":
                    totalUI.showTotal();
                    break;
                case "4":
                    System.out.println("THANKS, VISIT AGAIN.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option! Please enter 1-4.");
            }
        }
    }

    // ==========================================================
    // UTILITY FUNCTIONS (for formatting)
    // ==========================================================
    private String repeat(String ch, int count) {
        return ch.repeat(count);
    }

    private String center(String text, int width) {
        int left = (width - text.length()) / 2;
        int right = width - text.length() - left;
        return " ".repeat(left) + text + " ".repeat(right);
    }
}
