package com.mycompany.studentgrademan;

import java.util.Scanner;

public class StudentGradeMan {

    public static double getAverage(double grade1, double grade2, double grade3) {
        return (grade1 + grade2 + grade3) / 3.0;
    }

    public static String getRemarks(double ave) {
        if (ave >= 60) {
            return "Passed";
        } else {
            return "Failed";
        }
    }

    public static void studInfo(String studentNumber, String studentName,
                                String course, String yearLevel) {
        System.out.println("\n--- Student Information ---");
        System.out.printf("%-21s: %s%n", "Student Number", studentNumber);
        System.out.printf("%-21s: %s%n", "Student Name", studentName);
        System.out.printf("%-21s: %s%n", "Course", course);
        System.out.printf("%-21s: %s%n", "Year Level", yearLevel);
    }

    public static String getEquiv(double ave, char choice) {
        switch (choice) {
            case 'L':
            case 'l':
                if (ave >= 90) return "A";
                else if (ave >= 83) return "B";
                else if (ave >= 75) return "C";
                else if (ave >= 60) return "D";
                else return "F";

            case 'N':
            case 'n':
                if (ave >= 96) return "4.00";
                else if (ave >= 90) return "3.50";
                else if (ave >= 84) return "3.00";
                else if (ave >= 77) return "2.50";
                else if (ave >= 70) return "2.00";
                else return "1.00";

            default:
                return "No Match!!!";
        }
    }

    public static void displayResult(double ave, char choice) {
        System.out.println("\n--- Grade Result ---");
        System.out.printf("%-21s: %.2f%n", "Average is", ave);
        String equiv = getEquiv(ave, choice);

        switch (choice) {
            case 'L':
            case 'l':
                System.out.printf("%-21s: %s%n", "Letter Grade is", equiv);
                break;
            case 'N':
            case 'n':
                System.out.printf("%-21s: %s%n", "Numeric Grade is", equiv);
                break;
            default:
                System.out.println("No Match!!!");
                break;
        }

        System.out.printf("%-21s: %s%n", "Remarks", getRemarks(ave));
    }

    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            System.out.println("--- Student Modular Grading System ---");

            System.out.print("Student Number: ");
            String studentNumber = in.nextLine();

            System.out.print("Student Name: ");
            String studentName = in.nextLine();

            System.out.print("Course: ");
            String course = in.nextLine();

            System.out.print("Year Level: ");
            String yearLevel = in.nextLine();

            studInfo(studentNumber, studentName, course, yearLevel);

            System.out.println("\nEnter Grades:");
            System.out.print("Grade 1: ");
            double grade1 = in.nextDouble();

            System.out.print("Grade 2: ");
            double grade2 = in.nextDouble();

            System.out.print("Grade 3: ");
            double grade3 = in.nextDouble();

            System.out.print("\nDisplay Letter Grade or Numeric Grade [L|N]? ");
            char choice = in.next().charAt(0);

            double ave = getAverage(grade1, grade2, grade3);
            displayResult(ave, choice);
        }
    }
}