package ra.entity;

import java.util.List;
import java.util.Scanner;

public class Student {
    private String studentId;
    private String studentName;
    private int age;
    private double gpa;

    // Constructor
    public Student() {}

    public Student(String studentId, String studentName, int age, double gpa) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.gpa = gpa;
    }

    // Getter/Setter
    public String getstudentId() {
        return studentId;
    }

    public void setstudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getstudentName() {
        return studentName;
    }

    public void setstudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 18) {
            this.age = age;
        }
    }


    public double getgpa() {
        return gpa;
    }

    public void setgpa(double gpa) {
        if (gpa >= 0 && gpa <= 10) {
            this.gpa = gpa;
        }
    }

    // Input
    public void inputData(Scanner scanner, List<Student> students) {
        // studentId (không trùng)
        while (true) {
            System.out.print("Nhập mã sinh viên: ");
            studentId = scanner.nextLine();
            boolean exists = students.stream()
                    .anyMatch(u -> u.getstudentId().equals(studentId));
            if (!exists) break;
            System.out.println("Mã sinh viên đã tồn tại, nhập lại!");
        }

        // studentName
        System.out.print("Nhập tên sinh viên: ");
        studentName = scanner.nextLine();

        // age
        while (true) {
            try {
                System.out.print("Nhập tuổi (>=18): ");
                age = Integer.parseInt(scanner.nextLine());
                if (age >= 18) break;
            } catch (Exception e) {}
            System.out.println("Tuổi không hợp lệ!");
        }


        // gpa
        while (true) {
            try {
                System.out.print("Nhập điểm (0-10): ");
                gpa = Double.parseDouble(scanner.nextLine());
                if (gpa >= 0 && gpa <= 10) break;
            } catch (Exception e) {}
            System.out.println("Điểm không hợp lệ!");
        }
    }

    // Display
    public void displayData() {
        System.out.printf("%-10s %-20s %-5d %-5.2f\n",
                studentId, studentName, age, gpa);
    }
}