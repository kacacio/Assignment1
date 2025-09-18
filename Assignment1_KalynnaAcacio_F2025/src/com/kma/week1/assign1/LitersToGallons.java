package com.kma.week1.assign1;

import java.util.Scanner;

public class LitersToGallons {
    private static final double LITERS_TO_GALLONS = 0.264172;

    public void convert(Scanner sc) {
        System.out.print("Enter liters: ");
        double liters = readDouble(sc);
        double gallons = liters * LITERS_TO_GALLONS;
        System.out.printf("%.4f liters = %.4f gallons%n", liters, gallons);
    }

    private double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }
        return sc.nextDouble();
    }
}
