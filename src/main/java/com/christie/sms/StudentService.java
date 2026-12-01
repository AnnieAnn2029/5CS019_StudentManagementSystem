package com.christie.sms;

import java.util.List;

// Connects the REST controller to StudentDAO database methods
public class StudentService {
    private StudentDAO studentDAO = new StudentDAO();

    // Saves a new student to MySQL
    public void insertStudent(Student student) {
        studentDAO.insertStudent(student);
    }

    // Returns all students from MySQL
    public List<Student> getStudents() {
        return studentDAO.getAllStudents();
    }

    // Updates an existing student in MySQL
    public void updateStudent(Student student) {
        studentDAO.updateStudent(student);
    }

    // Deletes a student by ID from MySQL
    public void deleteStudent(int id) {
        studentDAO.deleteStudent(id);
    }
}
