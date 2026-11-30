package com.christie.sms;

import java.util.List;
import java.util.Scanner;

// Manages students, statistics, histogram, and syncs with MySQL via StudentDAO
public class Classroom {
    private List<Student> students;
    private StudentDAO studentDAO;

    // Predefined list of lessons to prevent typing errors
    private static final String[] AVAILABLE_LESSONS = {
        "Math", "English", "Science", "History", "Computer Studies"
    };

    // Loads any existing students from MySQL when Classroom is created
    public Classroom() {
        this.studentDAO = new StudentDAO();
        this.students = studentDAO.getAllStudents();
    }

    public List<Student> getStudents() {
        return students;
    }

    // Displays the lesson list and returns the user's chosen subject
    private String chooseSubject(Scanner scanner) {
        System.out.println("Select a Lesson:");
        for (int i = 0; i < AVAILABLE_LESSONS.length; i++) {
            System.out.println((i + 1) + ". " + AVAILABLE_LESSONS[i]);
        }

        int choice = 0;
        while (choice < 1 || choice > AVAILABLE_LESSONS.length) {
            System.out.print("Enter lesson number (1-" + AVAILABLE_LESSONS.length + "): ");
            choice = scanner.nextInt();
            scanner.nextLine();
        }
        return AVAILABLE_LESSONS[choice - 1];
    }

    // Prompts user to add students and saves them to MySQL
    public void enterDetails(Scanner scanner) {
        System.out.print("Enter the number of students to add: ");
        int count = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Student " + (i + 1) + " ---");
            System.out.print("Enter Student ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            // Prevents adding a student if that ID already exists
            boolean idExists = false;
            for (Student s : students) {
                if (s.getId() == id) {
                    idExists = true;
                    break;
                }
            }
            if (idExists) {
                System.out.println("A student with ID " + id + " already exists! Use Option 2 or 4 instead.");
                continue;
            }

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Surname: ");
            String surname = scanner.nextLine();

            Student student = new Student(id, name, surname);

            System.out.print("How many lessons does this student have? ");
            int lessonCount = scanner.nextInt();
            scanner.nextLine();

            for (int j = 0; j < lessonCount; j++) {
                String subject = chooseSubject(scanner);

                System.out.print("Enter Mark for " + subject + ": ");
                double mark = scanner.nextDouble();
                scanner.nextLine();

                student.addLesson(subject, mark);
            }

            studentDAO.insertStudent(student);
            students.add(student);
        }
    }

    // Adds a new lesson and mark to an existing student and updates MySQL
    public void addLessonToStudent(Scanner scanner) {
        System.out.print("Enter the Student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Student existing = null;
        for (Student s : students) {
            if (s.getId() == id) {
                existing = s;
                break;
            }
        }

        if (existing == null) {
            System.out.println("Student ID not found.");
            return;
        }

        String subject = chooseSubject(scanner);

        System.out.print("Enter Mark for " + subject + ": ");
        double mark = scanner.nextDouble();
        scanner.nextLine();

        existing.addLesson(subject, mark);
        studentDAO.updateStudent(existing);
        System.out.println("Lesson and mark added for " + existing.getName() + ".");
    }

    // Updates an existing student's details and lessons in MySQL
    public void updateStudentDetails(Scanner scanner) {
        System.out.print("Enter the Student ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Student existing = null;
        for (Student s : students) {
            if (s.getId() == id) {
                existing = s;
                break;
            }
        }

        if (existing == null) {
            System.out.println("Student ID not found.");
            return;
        }

        System.out.print("Enter new Name: ");
        existing.setName(scanner.nextLine());

        System.out.print("Enter new Surname: ");
        existing.setSurname(scanner.nextLine());

        existing.getLessons().clear();
        System.out.print("How many lessons does this student have? ");
        int lessonCount = scanner.nextInt();
        scanner.nextLine();

        for (int j = 0; j < lessonCount; j++) {
            String subject = chooseSubject(scanner);

            System.out.print("Enter Mark for " + subject + ": ");
            double mark = scanner.nextDouble();
            scanner.nextLine();

            existing.addLesson(subject, mark);
        }

        studentDAO.updateStudent(existing);
    }

    // Deletes a student by ID from MySQL and the list
    public void deleteStudentDetails(Scanner scanner) {
        System.out.print("Enter the Student ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        studentDAO.deleteStudent(id);
        students.removeIf(s -> s.getId() == id);
    }

    // Searches for a student by name and surname
    public void searchStudent(Scanner scanner) {
        System.out.print("Enter the name of the student: ");
        String searchName = scanner.nextLine();
        System.out.print("Enter the surname of the student: ");
        String searchSurname = scanner.nextLine();

        boolean found = false;
        for (Student s : students) {
            if (s.getName().equalsIgnoreCase(searchName) && s.getSurname().equalsIgnoreCase(searchSurname)) {
                System.out.println(s.getDetails());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // Displays the statistics sub-menu
    public void statistics(Scanner scanner) {
        if (students.isEmpty()) {
            System.out.println("No students entered yet.");
            return;
        }

        System.out.println("\n--- Statistics ---");
        System.out.println("1. Calculate Class Average");
        System.out.println("2. Passes and Fails");
        System.out.println("3. Highest Average Mark");
        System.out.println("4. Lowest Average Mark");
        System.out.print("Please make a choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.printf("Class Average: %.2f%n", calculateClassAverage());
                break;
            case 2:
                passesAndFails();
                break;
            case 3:
                highestMark();
                break;
            case 4:
                lowestMark();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    // Calculates the overall average mark across all students
    public double calculateClassAverage() {
        if (students.isEmpty()) return 0.0;
        double total = 0;
        for (Student s : students) {
            total += s.calculateAverageMark();
        }
        return total / students.size();
    }

    // Counts and prints how many students passed or failed
    public void passesAndFails() {
        int pass = 0;
        int fail = 0;
        for (Student s : students) {
            if (s.calculateAverageMark() >= 50) {
                pass++;
            } else {
                fail++;
            }
        }
        System.out.println("Number of Students that Passed: " + pass);
        System.out.println("Number of Students that Failed: " + fail);
    }

    // Finds and prints the student with the highest average mark
    public void highestMark() {
        Student topStudent = students.get(0);
        for (Student s : students) {
            if (s.calculateAverageMark() > topStudent.calculateAverageMark()) {
                topStudent = s;
            }
        }
        System.out.printf("Highest Average: %.2f (%s %s)%n",
                topStudent.calculateAverageMark(), topStudent.getName(), topStudent.getSurname());
    }

    // Finds and prints the student with the lowest average mark
    public void lowestMark() {
        Student lowestStudent = students.get(0);
        for (Student s : students) {
            if (s.calculateAverageMark() < lowestStudent.calculateAverageMark()) {
                lowestStudent = s;
            }
        }
        System.out.printf("Lowest Average: %.2f (%s %s)%n",
                lowestStudent.calculateAverageMark(), lowestStudent.getName(), lowestStudent.getSurname());
    }

    // Converts a numerical mark into a letter grade (A-F)
    public char getGrade(double mark) {
        if (mark >= 80) return 'A';
        if (mark >= 70) return 'B';
        if (mark >= 60) return 'C';
        if (mark >= 50) return 'D';
        return 'F';
    }

    // Displays a star (*) histogram by chosen lesson or overall student averages
    public void histogram(Scanner scanner) {
        if (students.isEmpty()) {
            System.out.println("No students entered yet.");
            return;
        }

        System.out.println("\n--- Histogram Options ---");
        System.out.println("1. By Specific Lesson");
        System.out.println("2. All Lessons (Each Student's Average)");
        System.out.print("Please make a choice: ");
        int option = scanner.nextInt();
        scanner.nextLine();

        String gradeA = "", gradeB = "", gradeC = "", gradeD = "", gradeF = "";
        String title = "";

        if (option == 1) {
            String subject = chooseSubject(scanner);
            title = "Grade Histogram for " + subject;
            boolean hasMarks = false;

            for (Student s : students) {
                if (s.getLessons().containsKey(subject)) {
                    hasMarks = true;
                    char grade = getGrade(s.getLessons().get(subject));
                    switch (grade) {
                        case 'A': gradeA += "*"; break;
                        case 'B': gradeB += "*"; break;
                        case 'C': gradeC += "*"; break;
                        case 'D': gradeD += "*"; break;
                        case 'F': gradeF += "*"; break;
                    }
                }
            }

            if (!hasMarks) {
                System.out.println("No marks recorded for " + subject + " yet.");
                return;
            }
        } else if (option == 2) {
            title = "Grade Histogram (All Lessons Average)";
            for (Student s : students) {
                char grade = getGrade(s.calculateAverageMark());
                switch (grade) {
                    case 'A': gradeA += "*"; break;
                    case 'B': gradeB += "*"; break;
                    case 'C': gradeC += "*"; break;
                    case 'D': gradeD += "*"; break;
                    case 'F': gradeF += "*"; break;
                }
            }
        } else {
            System.out.println("Invalid choice.");
            return;
        }

        System.out.println("\n--- " + title + " ---");
        System.out.println("Grade A \t" + gradeA);
        System.out.println("Grade B \t" + gradeB);
        System.out.println("Grade C \t" + gradeC);
        System.out.println("Grade D \t" + gradeD);
        System.out.println("Grade F \t" + gradeF);
    }

}