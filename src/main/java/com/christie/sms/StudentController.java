package com.christie.sms;

import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Exposes REST API endpoints for managing students
@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService = new StudentService();

    // Creates a new student
    @PostMapping("/add")
    public String addStudent(@RequestBody Student student) {
        studentService.insertStudent(student);
        return "Student inserted successfully!";
    }

    // Retrieves all students
    @GetMapping("/list")
    public List<Student> getAllStudents() {
        return studentService.getStudents();
    }

    // Updates an existing student by ID
    @PutMapping("/update/{id}")
    public String updateStudent(@PathVariable int id, @RequestBody Student student) {
        student.setId(id);
        studentService.updateStudent(student);
        return "Student updated successfully!";
    }

    // Deletes a student by ID
    @DeleteMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully!";
    }
}
