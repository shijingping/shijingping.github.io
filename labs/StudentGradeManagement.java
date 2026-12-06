package com.mycompany.studentgrademanagement;

import java.util.Scanner;

public class StudentGradeManagement {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 3D Array: [Sections][Students per section][Subjects per student]
        double[][][] grades = new double[2][3][3];

        String[] subjectNames = {"Java", "Database", "Networking"};

        System.out.println("======================================");
        System.out.println("     STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("======================================");

        // 1. Input grades using Scanner and nested FOR loops
        for (int s = 0; s < 2; s++) {
            System.out.println("\n--------------------------------------");
            System.out.println(" ENTERING GRADES FOR SECTION " + (s + 1));
            System.out.println("--------------------------------------");

            for (int st = 0; st < 3; st++) {
                System.out.println("Student " + (st + 1) + ":");

                for (int sub = 0; sub < 3; sub++) {
                    System.out.print("Enter grade for " + subjectNames[sub] + ": ");
                    grades[s][st][sub] = scanner.nextDouble();
                }
            }
        }

        // 2. Display all stored grades
        System.out.println("\n======================================");
        System.out.println("       STORED STUDENT GRADES REPORT");
        System.out.println("======================================");

        for (int s = 0; s < 2; s++) {
            System.out.println("\n[Section " + (s + 1) + "]");

            for (int st = 0; st < 3; st++) {
                System.out.print("Student " + (st + 1) + " - ");

                for (int sub = 0; sub < 3; sub++) {
                    System.out.print(subjectNames[sub] + ": "
                            + grades[s][st][sub] + "  ");
                }

                System.out.println();
            }
        }

        // 3. Calculate student averages and section averages
        System.out.println("\n======================================");
        System.out.println("      AVERAGE CALCULATIONS & SUMMARY");
        System.out.println("======================================");

        for (int s = 0; s < 2; s++) {
            double sectionTotalSum = 0;
            int sectionGradeCount = 0;

            System.out.println("\n--- Section " + (s + 1) + " Breakdown ---");

            for (int st = 0; st < 3; st++) {
                double studentSum = 0;

                for (int sub = 0; sub < 3; sub++) {
                    studentSum += grades[s][st][sub];
                }

                double studentAvg = studentSum / 3.0;
                System.out.printf("Student %d Average: %.2f%n",
                        (st + 1), studentAvg);

                sectionTotalSum += studentSum;
                sectionGradeCount += 3;
            }

            double sectionAvg = sectionTotalSum / sectionGradeCount;
            System.out.printf(">> Overall Section %d Average: %.2f%n",
                    (s + 1), sectionAvg);
        }

        System.out.println("\n======================================");
        System.out.println("Program completed successfully.");
        scanner.close();
    }
}
