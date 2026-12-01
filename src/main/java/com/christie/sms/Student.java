package com.christie.sms;

import java.util.HashMap;
import java.util.Map;

// Represents a student who inherits from Person and stores decimal lesson marks
public class Student extends Person {
    private Map<String, Double> lessons;

    // Default constructor required for Spring Boot JSON mapping
    public Student() {
        super();
        this.lessons = new HashMap<>();
    }

    // Creates a new Student with an ID, first name, and surname
    public Student(int id, String name, String surname) {
        super(id, name, surname);
        this.lessons = new HashMap<>();
    }

    // Adds or updates a lesson and its decimal mark for this student
    public void addLesson(String subject, double mark) {
        lessons.put(subject, mark);
    }

    public Map<String, Double> getLessons() {
        return lessons;
    }

    public void setLessons(Map<String, Double> lessons) {
        this.lessons = lessons;
    }

    // Calculates the student's average mark across all their lessons
    public double calculateAverageMark() {
        if (lessons.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (double mark : lessons.values()) {
            total += mark;
        }
        return total / lessons.size();
    }

    @Override
    public String getDetails() {
        return String.format("ID: %d | %s %s | Lessons: %s | Average: %.2f",
                getId(), getName(), getSurname(), lessons.toString(), calculateAverageMark());
    }
}