package com.christie.sms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

// Handles CRUD database operations for students and their lessons
public class StudentDAO {

    // Inserts a new student and all their lessons into MySQL
    public void insertStudent(Student student) {
        String studentSql = "INSERT INTO students (id, name, surname) VALUES (?, ?, ?)";
        String lessonSql = "INSERT INTO student_lessons (student_id, subject_name, mark) VALUES (?, ?, ?)";

        try (Connection conn = DBConnector.getConnection();
             PreparedStatement studentStmt = conn.prepareStatement(studentSql);
             PreparedStatement lessonStmt = conn.prepareStatement(lessonSql)) {

            studentStmt.setInt(1, student.getId());
            studentStmt.setString(2, student.getName());
            studentStmt.setString(3, student.getSurname());
            studentStmt.executeUpdate();

            for (Map.Entry<String, Double> entry : student.getLessons().entrySet()) {
                lessonStmt.setInt(1, student.getId());
                lessonStmt.setString(2, entry.getKey());
                lessonStmt.setDouble(3, entry.getValue());
                lessonStmt.executeUpdate();
            }

            System.out.println("Student saved to database.");
        } catch (SQLException e) {
            System.out.println("Insert error: " + e.getMessage());
        }
    }

    // Retrieves all students along with their lesson marks from MySQL
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String studentSql = "SELECT * FROM students";
        String lessonSql = "SELECT subject_name, mark FROM student_lessons WHERE student_id = ?";

        try (Connection conn = DBConnector.getConnection();
             PreparedStatement studentStmt = conn.prepareStatement(studentSql);
             PreparedStatement lessonStmt = conn.prepareStatement(lessonSql);
             ResultSet rs = studentStmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String surname = rs.getString("surname");
                Student student = new Student(id, name, surname);

                lessonStmt.setInt(1, id);
                try (ResultSet lessonRs = lessonStmt.executeQuery()) {
                    while (lessonRs.next()) {
                        student.addLesson(lessonRs.getString("subject_name"), lessonRs.getDouble("mark"));
                    }
                }
                students.add(student);
            }
        } catch (SQLException e) {
            System.out.println("Read error: " + e.getMessage());
        }
        return students;
    }

    // Updates a student's name, surname, and lesson marks in MySQL
    public void updateStudent(Student student) {
        String updateSql = "UPDATE students SET name = ?, surname = ? WHERE id = ?";
        String deleteLessonsSql = "DELETE FROM student_lessons WHERE student_id = ?";
        String insertLessonSql = "INSERT INTO student_lessons (student_id, subject_name, mark) VALUES (?, ?, ?)";

        try (Connection conn = DBConnector.getConnection();
             PreparedStatement updateStmt = conn.prepareStatement(updateSql);
             PreparedStatement deleteStmt = conn.prepareStatement(deleteLessonsSql);
             PreparedStatement insertStmt = conn.prepareStatement(insertLessonSql)) {

            updateStmt.setString(1, student.getName());
            updateStmt.setString(2, student.getSurname());
            updateStmt.setInt(3, student.getId());
            updateStmt.executeUpdate();

            deleteStmt.setInt(1, student.getId());
            deleteStmt.executeUpdate();

            for (Map.Entry<String, Double> entry : student.getLessons().entrySet()) {
                insertStmt.setInt(1, student.getId());
                insertStmt.setString(2, entry.getKey());
                insertStmt.setDouble(3, entry.getValue());
                insertStmt.executeUpdate();
            }

            System.out.println("Student updated in database.");
        } catch (SQLException e) {
            System.out.println("Update error: " + e.getMessage());
        }
    }

    // Deletes a student and their lessons from MySQL by ID
    public void deleteStudent(int id) {
        String deleteSql = "DELETE FROM students WHERE id = ?";

        try (Connection conn = DBConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(deleteSql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Student deleted from database.");
        } catch (SQLException e) {
            System.out.println("Delete error: " + e.getMessage());
        }
    }
}
