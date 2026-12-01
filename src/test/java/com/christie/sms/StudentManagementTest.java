package com.christie.sms;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

// Unit tests for Student and Classroom calculations
public class StudentManagementTest {

    // Tests calculating a student's average across multiple decimal marks
    @Test
    public void testStudentAverageCalculation() {
        Student student = new Student(1, "Martha", "Sacco");
        student.addLesson("Math", 80.5);
        student.addLesson("English", 69.5);

        assertEquals(75.0, student.calculateAverageMark(), 0.01);
    }

    // Tests that a student with no lessons returns an average of 0.0
    @Test
    public void testStudentAverageWithNoLessons() {
        Student student = new Student(2, "John", "Doe");
        assertEquals(0.0, student.calculateAverageMark(), 0.01);
    }

    // Tests grade boundaries (A, B, C, D, F) in Classroom
    @Test
    public void testGradeBoundaries() {
        Classroom classroom = new Classroom();
        assertEquals('A', classroom.getGrade(85.0));
        assertEquals('B', classroom.getGrade(72.5));
        assertEquals('C', classroom.getGrade(64.0));
        assertEquals('D', classroom.getGrade(50.0));
        assertEquals('F', classroom.getGrade(42.0));
    }

    // Tests formatted student details output
    @Test
    public void testStudentDetailsFormat() {
        Student student = new Student(10, "Alex", "Borg");
        student.addLesson("Science", 90.0);
        String details = student.getDetails();

        assertTrue(details.contains("Alex Borg"));
        assertTrue(details.contains("90.00"));
    }
    // Tests the REST controller GET endpoint returns a valid list
    @Test
    public void testGetAllStudentsEndpoint() {
        StudentController controller = new StudentController();
        assertTrue(controller.getAllStudents() != null);
    }

    // Tests the REST controller POST, PUT, and DELETE endpoints end-to-end
    @Test
    public void testRestControllerCrudEndpoints() {
        StudentController controller = new StudentController();

        Student testStudent = new Student(999, "Test", "Student");
        testStudent.addLesson("Math", 85.0);

        String addResponse = controller.addStudent(testStudent);
        assertEquals("Student inserted successfully!", addResponse);

        testStudent.setSurname("Updated");
        String updateResponse = controller.updateStudent(999, testStudent);
        assertEquals("Student updated successfully!", updateResponse);

        String deleteResponse = controller.deleteStudent(999);
        assertEquals("Student deleted successfully!", deleteResponse);
    }

}
