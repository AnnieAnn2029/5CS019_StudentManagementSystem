package com.christie.sms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

//Connects to the MySQL database and sets up the tables. 
public class DBConnector extends Credentials {
    private static final String SERVER_URL = "jdbc:mysql://localhost:3306/";
    private static final String DB_NAME = "student_management_db";
    protected static final String JDBC_URL = SERVER_URL + DB_NAME;

    // Opens a connection to the database.
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, username, password);
    }

    // Creates the database and tables if they don't exist yet. 
    public static void initializeDatabase() {
        try (Connection conn = DriverManager.getConnection(SERVER_URL, username, password);
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
            stmt.executeUpdate("USE " + DB_NAME);

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS students (" +
                "id INT PRIMARY KEY, " +
                "name VARCHAR(50) NOT NULL, " +
                "surname VARCHAR(50) NOT NULL)"
            );

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS student_lessons (" +
                "lesson_id INT AUTO_INCREMENT PRIMARY KEY, " +
                "student_id INT NOT NULL, " +
                "subject_name VARCHAR(50) NOT NULL, " +
                "mark Double NOT NULL, " +
                "FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE)"
            );

            System.out.println("Database ready.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
