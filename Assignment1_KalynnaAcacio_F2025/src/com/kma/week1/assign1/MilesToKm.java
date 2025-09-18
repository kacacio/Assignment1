package com.kma.week1.assign1;

import java.util.Scanner;

public class MilesToKm {
    private static final double MILES_TO_KM = 1.60934;

    public void convert(Scanner sc) {
        System.out.print("Enter miles: ");
        double miles = readDouble(sc);
        double km = miles * MILES_TO_KM;
        System.out.printf("%.4f miles = %.4f kilometers%n", miles, km);
    }

    private double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }
        return sc.nextDouble();
    }
}
