package com.christie.sms;

import java.util.Scanner;

// Runs the console menu and connects to the database on startup
public class Main {
    public static void main(String[] args) {
        DBConnector.initializeDatabase();

        Scanner scanner = new Scanner(System.in);
        Classroom classroom = new Classroom();
        int choice = 0;

        do {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Enter Student Details");
            System.out.println("2. Add Lesson & Mark to a Student");
            System.out.println("3. Search for a Student");
            System.out.println("4. Update Student Details");
            System.out.println("5. Delete a Student");
            System.out.println("6. Statistics");
            System.out.println("7. Grade Histogram");
            System.out.println("8. Exit");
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
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-8.");
            }
        } while (choice != 8);

        scanner.close();
    }
}
