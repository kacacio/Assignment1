package com.kma.week1.assign1;

import java.util.Scanner;

public class DriverMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Assignment 1 Menu ===");
        System.out.println("1) Grade Calculation (A–F)");
        System.out.println("2) Miles → Kilometers");
        System.out.println("3) Liters → Gallons");
        System.out.println("4) CAD → USD (enter today’s rate)");
        System.out.println("5) Run ALL (1–4) sequentially");
        System.out.print("Choose option (1-5): ");

        int choice = safeInt(sc);

        switch (choice) {
            case 1 -> new GradeCalculation().GradeCalc(sc);          
            case 2 -> new MilesToKm().convert(sc);
            case 3 -> new LitersToGallons().convert(sc);
            case 4 -> new CurrencyConverter().convert(sc);
            case 5 -> {
                new GradeCalculation().GradeCalc(sc);
                System.out.println();
                new MilesToKm().convert(sc);
                System.out.println();
                new LitersToGallons().convert(sc);
                System.out.println();
                new CurrencyConverter().convert(sc);
            }
            default -> System.out.println("Invalid option.");
        }

        sc.close();
        System.out.println("\nDone. Goodbye!");
    }

    private static int safeInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a number: ");
            sc.next();
        }
        return sc.nextInt();
    }
}
