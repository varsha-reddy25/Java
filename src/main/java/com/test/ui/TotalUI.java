package com.test.ui;

import com.test.service.PropertyService;
import com.test.service.VehicleService;

public class TotalUI {

    PropertyService propertyService;
    VehicleService vehicleService;

    public TotalUI(PropertyService ps, VehicleService vs) {
        this.propertyService = ps;
        this.vehicleService = vs;
    }
//ui
    public void showTotal() {

        double p = propertyService.getTotalPropertyTax();
        double v = vehicleService.getTotalVehicleTax();

        System.out.println("\n-----------------------------------");
        System.out.println(" SR NO.   PARTICULAR    QUANTITY     TAX");
        System.out.println("-----------------------------------");

        System.out.printf("  %-7d %-12s %-10d %.2f\n",
                1, "PROPERTIES", propertyService.getAll().size(), p);

        System.out.printf("  %-7d %-12s %-10d %.2f\n",
                2, "VEHICLES", vehicleService.getAll().size(), v);

        System.out.println("-----------------------------------");
        System.out.printf(" TOTAL = %.2f\n", (p + v));
    }

}

