package com.college.system;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentManager 
{

    public void addStudent(Student student) 
    {
        String query = "INSERT INTO students (name, email, department) VALUES (?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) 
        {
            
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getDepartment());
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) 
            {
                System.out.println("Student added successfully!");
            }
        } 
        catch (SQLException e) 
        {
            System.out.println("Error adding student. Email might already exist.");
        }
    }

    public void viewAllStudents() 
    {
        String query = "SELECT * FROM students";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) 
        {
            
            System.out.println("--- Student List ---");
            while (rs.next()) 
            {
                System.out.println("ID: " + rs.getInt("student_id") + 
                                   " | Name: " + rs.getString("name") + 
                                   " | Dept: " + rs.getString("department"));
            }
            System.out.println("--------------------");
            
        } 
        catch (SQLException e) 
        {
            e.printStackTrace();
        }
    }
   
    public void updateStudent(int id, String newName, String newEmail, String newDepartment) 
    {
        String query = "UPDATE students SET name = ?, email = ?, department = ? WHERE student_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) 
        {
            
            pstmt.setString(1, newName);
            pstmt.setString(2, newEmail);
            pstmt.setString(3, newDepartment);
            pstmt.setInt(4, id);
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) 
            {
                System.out.println("Success: Student ID " + id + " has been updated!");
            } 
            else 
            {
                System.out.println("Error: Student ID " + id + " not found.");
            }
        } 
        catch (SQLException e) 
        {
            System.out.println("Error updating student in the database.");
            e.printStackTrace();
        }
    }

    public void deleteStudent(int id) 
    {
        String query = "DELETE FROM students WHERE student_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) 
        {
            
            pstmt.setInt(1, id); 
            
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) 
            {
                System.out.println("Success: Student ID " + id + " has been deleted!");
            } 
            else 
            {
                System.out.println("Error: Student ID " + id + " not found.");
            }
        } 
        catch (SQLException e) 
        {
            System.out.println("Error deleting student from the database.");
            e.printStackTrace();
        }
    }
}