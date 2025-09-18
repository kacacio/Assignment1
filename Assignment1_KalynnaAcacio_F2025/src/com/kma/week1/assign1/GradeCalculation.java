package com.kma.week1.assign1;

import java.util.Scanner;

public class GradeCalculation {
        public void GradeCalc(Scanner sc) {
        int[] marks = new int[6];
        int total = 0;

        for (int i = 0; i < marks.length; i++) {
            System.out.print("Enter Marks of Subject " + (i + 1) + ": ");
            marks[i] = readIntInRange(sc, 0, 100);
            total += marks[i];
        }

        float avg = total / 6f;

        char grade;
        if (avg >= 90)      grade = 'A';
        else if (avg >= 80) grade = 'B';
        else if (avg >= 70) grade = 'C';
        else if (avg >= 60) grade = 'D';
        else                grade = 'F';

        System.out.println("Average = " + avg);
        System.out.println("Grade = " + grade);
    }

    private int readIntInRange(Scanner sc, int min, int max) {
        while (true) {
            while (!sc.hasNextInt()) {
                System.out.print("Enter a valid integer: ");
                sc.next();
            }
            int v = sc.nextInt();
            if (v >= min && v <= max) return v;
            System.out.print("Enter a value between " + min + " and " + max + ": ");
        }
    }
}
