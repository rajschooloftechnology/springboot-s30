
package com.school.main;

import java.time.LocalDate;
import java.util.Scanner;

import com.school.config.DBConnection;
import com.school.controller.SchoolController;
import com.school.entity.Student;

public class Main {

    public static void main(String[] args) {

        SchoolController controller = new SchoolController();
        DBConnection dbConnection = new DBConnection();

        Scanner sc = new Scanner(System.in);

        // Check Database Connection
        dbConnection.CheckConnection();

        int choice = 0;

        do {

            System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student By ID");
            System.out.println("3. Delete Student By ID");
            System.out.println("4. View All Students");
            System.out.println("5. View Student By ID");
            System.out.println("6. Exit");
            System.out.println("===============================================");

            System.out.print("Enter your choice: ");

            try {

                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                // 1. Add Student
                case 1:

                    try {

                        System.out.println("\n========== ADD STUDENT ==========");

                        System.out.print("Enter Student Admission Number: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Full Name: ");
                        String fullname = sc.nextLine();

                        System.out.print("Enter Grade: ");
                        String grade = sc.nextLine();

                        System.out.print("Enter Gender: ");
                        String gender = sc.nextLine();

                        System.out.print("Enter DOB (YYYY-MM-DD): ");
                        LocalDate dob = LocalDate.parse(sc.nextLine());

                        System.out.print("Enter Address: ");
                        String address = sc.nextLine();

                        Student student = new Student(
                                id, fullname, grade,
                                gender, dob, address
                        );

                        controller.addStudentController(student);

                    } catch (Exception e) {

                        System.out.println("Error: " + e.getMessage());

                    }

                    break;


                // 2. Update Student
                case 2:

                	 try {

                	        System.out.println("\n========== UPDATE STUDENT ==========");

                	        System.out.print("Enter Admission Number: ");
                	        int id = Integer.parseInt(sc.nextLine());

                	        // Fetch Existing Student
                	        Student oldStudent = controller.getStudentByAdmNo(id);

                	        if (oldStudent == null) {
                	            System.out.println("Student not found!");
                	            break;
                	        }

                	        // Display Existing Student Details
                	        System.out.println("\n========== EXISTING STUDENT DETAILS ==========");
                	        System.out.println(oldStudent);
                	        System.out.println("==============================================");

                	        System.out.println("\nPress ENTER to keep the existing value.");

                	        // Updated Full Name
                	        System.out.print("Enter Full Name [" + oldStudent.getFullname() + "]: ");
                	        String fullname = sc.nextLine();

                	        if (fullname.isBlank()) {
                	            fullname = oldStudent.getFullname();
                	        }

                	        // Updated Grade
                	        System.out.print("Enter Grade [" + oldStudent.getGrade() + "]: ");
                	        String grade = sc.nextLine();

                	        if (grade.isBlank()) {
                	            grade = oldStudent.getGrade();
                	        }

                	        // Updated Gender
                	        System.out.print("Enter Gender [" + oldStudent.getGender() + "]: ");
                	        String gender = sc.nextLine();

                	        if (gender.isBlank()) {
                	            gender = oldStudent.getGender();
                	        }

                	        // Updated DOB
                	        System.out.print("Enter DOB [" + oldStudent.getDob() + "] (YYYY-MM-DD): ");
                	        String dobInput = sc.nextLine();

                	        LocalDate dob = dobInput.isBlank()
                	                ? oldStudent.getDob()
                	                : LocalDate.parse(dobInput);

                	        // Updated Address
                	        System.out.print("Enter Address [" + oldStudent.getAddress() + "]: ");
                	        String address = sc.nextLine();

                	        if (address.isBlank()) {
                	            address = oldStudent.getAddress();
                	        }

                	        // Create Updated Student Object
                	        Student updatedStudent = new Student(
                	                id, fullname, grade, gender, dob, address
                	        );

                	        System.out.println("\n========== UPDATED DETAILS ==========");
                	        System.out.println(updatedStudent);

                	        System.out.print("\nDo you want to save these changes? (Y/N): ");
                	        String confirmation = sc.nextLine();

                	        if (confirmation.equalsIgnoreCase("Y")) {

                	            controller.updateStudentByIdController(updatedStudent);

                	        } else {

                	            System.out.println("Update operation cancelled!");

                	        }

                	    } catch (Exception e) {

                	        System.out.println("Error: " + e.getMessage());

                	    }

                	    break;

                // 3. Delete Student
                case 3:

                    try {

                        System.out.println("\n========== DELETE STUDENT ==========");

                        System.out.print("Enter Admission Number: ");
                        int id = Integer.parseInt(sc.nextLine());

                        controller.deleteStudentByAdmNoController(id);

                    } catch (Exception e) {

                        System.out.println("Error: " + e.getMessage());

                    }

                    break;


                // 4. View All Students
                case 4:

                    try {

                        System.out.println("\n========== ALL STUDENTS ==========");

                        controller.viewAllStudentsController();

                    } catch (Exception e) {

                        System.out.println("Error: " + e.getMessage());

                    }

                    break;


                // 5. View Student By ID
                case 5:

                    try {

                        System.out.println("\n========== VIEW STUDENT ==========");

                        System.out.print("Enter Admission Number: ");
                        int id = Integer.parseInt(sc.nextLine());

                        controller.viewStudentByAdmNoController(id);

                    } catch (Exception e) {

                        System.out.println("Error: " + e.getMessage());

                    }

                    break;


                // 6. Exit
                case 6:

                    System.out.println("\nExiting Student Management System...");
                    System.out.println("Thank you!");

                    break;


                default:

                    System.out.println("Invalid Choice! Please select between 1 and 6.");

                }

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid numeric choice!");

            }

        } while (choice != 6);

        sc.close();

    }

}
