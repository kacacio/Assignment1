package com.kma.week1.assign1;

import java.util.Scanner;

public class CurrencyConverter {
    public void convert(Scanner sc) {
        System.out.print("Enter amount in CAD: ");
        double cad = readDouble(sc);

        System.out.print("Enter today's CAD→USD rate (e.g., 0.73): ");
        double rate = readPositive(sc);

        double usd = cad * rate;
        System.out.printf("%.2f CAD = %.2f USD (rate: %.6f)%n", cad, usd, rate);
    }

    private double readDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }
        return sc.nextDouble();
    }

    private double readPositive(Scanner sc) {
        double v;
        do {
            v = readDouble(sc);
            if (v <= 0) System.out.print("Enter a positive number: ");
        } while (v <= 0);
        return v;
    }
}
