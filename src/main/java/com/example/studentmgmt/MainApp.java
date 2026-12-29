package com.example.studentmgmt;

import com.example.studentmgmt.config.AppConfig;
import com.example.studentmgmt.model.Student;
import com.example.studentmgmt.service.FeeService;
import com.example.studentmgmt.service.StudentService;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.WebApplicationType;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = new SpringApplicationBuilder(AppConfig.class)
                .web(WebApplicationType.NONE).run(args);

        StudentService studentService = context.getBean(StudentService.class);
        FeeService feeService = context.getBean(FeeService.class);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== Student Management Menu ====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Assign Course");
            System.out.println("4. View All Students");
            System.out.println("5. Update Student Name");
            System.out.println("6. Delete Student");
            System.out.println("7. Make Fee Payment");
            System.out.println("8. Refund Payment");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");
            if (!sc.hasNextLine()) { context.close(); return; }
            int choice;
            try { choice = Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Invalid choice!"); continue; }

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter name: ");
                        String name = sc.nextLine().trim();
                        System.out.print("Enter balance: ");
                        double bal = Double.parseDouble(sc.nextLine().trim());
                        studentService.addStudent(name, bal);
                    }
                    case 2 -> {
                        System.out.print("Course name: ");
                        String cname = sc.nextLine().trim();
                        System.out.print("Duration: ");
                        String dur = sc.nextLine().trim();
                        studentService.addCourse(cname, dur);
                    }
                    case 3 -> {
                        System.out.print("Student ID: ");
                        int sid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Course ID: ");
                        int cid = Integer.parseInt(sc.nextLine().trim());
                        studentService.assignCourse(sid, cid);
                    }
                    case 4 -> {
                        System.out.println("All Students:");
                        for (Student s : studentService.viewAllStudents())
                            System.out.println(s);
                    }
                    case 5 -> {
                        System.out.print("Student ID: ");
                        int sid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("New Name: ");
                        String n = sc.nextLine().trim();
                        studentService.updateStudentName(sid, n);
                    }
                    case 6 -> {
                        System.out.print("Student ID: ");
                        int sid = Integer.parseInt(sc.nextLine().trim());
                        studentService.deleteStudent(sid);
                    }
                    case 7 -> {
                        System.out.print("Student ID: ");
                        int sid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Amount: ");
                        double amt = Double.parseDouble(sc.nextLine().trim());
                        feeService.makePayment(sid, amt);
                    }
                    case 8 -> {
                        System.out.print("Student ID: ");
                        int sid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Amount: ");
                        double amt = Double.parseDouble(sc.nextLine().trim());
                        feeService.refundPayment(sid, amt);
                    }
                    case 9 -> {
                        System.out.println("Exiting...");
                        context.close();
                        return;
                    }
                    default -> System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
