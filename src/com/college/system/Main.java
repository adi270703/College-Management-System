package com.college.system;

import java.util.Scanner;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        boolean running = true;

        System.out.println("Welcome to the College Management System");

        while (running) 
        {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update a Student");
            System.out.println("4. Delete a Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) 
            {
                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = scanner.nextLine();
                    
                    Student newStudent = new Student(name, email, dept);
                    manager.addStudent(newStudent);
                    break;
                case 2:
                    manager.viewAllStudents();
                    break;
                case 3:
                    System.out.print("Enter the ID of the student you want to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine(); 
                    
                    System.out.print("Enter New Name: ");
                    String newName = scanner.nextLine();
                    System.out.print("Enter New Email: ");
                    String newEmail = scanner.nextLine();
                    System.out.print("Enter New Department: ");
                    String newDept = scanner.nextLine();
                    
                    manager.updateStudent(updateId, newName, newEmail, newDept);
                    break;
                case 4:
                    System.out.print("Enter the ID of the student you want to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine(); 
                    
                    manager.deleteStudent(deleteId);
                    break;
                case 5:
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
}