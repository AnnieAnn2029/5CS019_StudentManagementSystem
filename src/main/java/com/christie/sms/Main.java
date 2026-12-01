package com.christie.sms;

import java.util.Scanner;

// Entry point for the Student Management System console application
public class Main {
    public static void main(String[] args) {
        DBConnector.initializeDatabase();
        Scanner scanner = new Scanner(System.in);
        Classroom classroom = new Classroom();
        int choice = 0;

        while (choice != 9) {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Enter Student Details");
            System.out.println("2. Add Lesson & Mark to a Student");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Details");
            System.out.println("5. Delete Student Details");
            System.out.println("6. Statistics");
            System.out.println("7. Grade Histogram");
            System.out.println("8. List All Students");
            System.out.println("9. Exit");
            System.out.print("Please make a choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    classroom.enterDetails(scanner);
                    break;
                case 2:
                    classroom.addLessonToStudent(scanner);
                    break;
                case 3:
                    classroom.searchStudent(scanner);
                    break;
                case 4:
                    classroom.updateStudentDetails(scanner);
                    break;
                case 5:
                    classroom.deleteStudentDetails(scanner);
                    break;
                case 6:
                    classroom.statistics(scanner);
                    break;
                case 7:
                    classroom.histogram(scanner);
                    break;
                case 8:
                    classroom.listAllStudents();
                    break;
                case 9:
                    System.out.println("Exiting Student Management System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 9.");
            }
        }
        scanner.close();
    }
}