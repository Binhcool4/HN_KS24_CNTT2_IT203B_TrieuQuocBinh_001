package ra.business;

import ra.entity.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class StudentBusiness {
    private static StudentBusiness instance;
    private List<Student> students;

    private StudentBusiness() {
        students = new ArrayList<>();
    }

    public static StudentBusiness getInstance() {
        if (instance == null) {
            instance = new StudentBusiness();
        }
        return instance;
    }

    public List<Student> getUsers() {
        return students;
    }

    // 1. Hiển thị
    public void displayList() {
        if (students.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        System.out.printf("%-10s %-20s %-5s %-5s\n",
                "ID", "Name", "Age", "gpa");
        students.forEach(Student::displayData);
    }

    // 2. Thêm
    public void addUser(Student student) {
        boolean exists = students.stream()
                .anyMatch(u -> u.getstudentId().equals(student.getstudentId()));
        if (exists) {
            System.out.println("Mã sinh viên đã tồn tại");
        } else {
            students.add(student);
        }
    }

    // 3. Tìm theo ID (Optional)
    public Optional<Student> findById(String id) {
        return students.stream()
                .filter(u -> u.getstudentId().equals(id))
                .findFirst();
    }

    // 4. Cập nhật
    public void updateUser(String id, Scanner scanner) {
        Optional<Student> optionalUser = findById(id);

        if (optionalUser.isEmpty()) {
            System.out.println("Mã sinh viên không tồn tại trong hệ thống");
            return;
        }

        Student student = optionalUser.get();

        System.out.println("1. Tên");
        System.out.println("2. Tuổi");
        System.out.println("3. gpa");
        System.out.print("Nhập số mục cần thay: ");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1:
                System.out.print("Nhập tên mới: ");
                student.setstudentName(scanner.nextLine());
                break;
            case 2:
                System.out.print("Nhập tuổi mới: ");
                student.setAge(Integer.parseInt(scanner.nextLine()));
                break;
            case 3:
                System.out.print("Nhập gpa mới: ");
                student.setgpa(Double.parseDouble(scanner.nextLine()));
                break;
        }
    }

    // 5. Xóa
    public void deleteUser(String id) {
        int sizeBefore = students.size();
        students.removeIf(u -> u.getstudentId().equals(id));
        if (sizeBefore == students.size()) {
            System.out.println("Mã sinh viên không tồn tại trong hệ thống");
        }
    }

    // 6. Tìm theo tên
    public void searchByName(String name) {
        List<Student> result = students.stream()
                .filter(u -> u.getstudentName().toLowerCase()
                        .contains(name.toLowerCase()))
                .toList();

        if (result.isEmpty()) {
            System.out.println("Không tìm thấy!");
        } else {
            result.forEach(Student::displayData);
            System.out.println("Tổng: " + result.size());
        }
    }


    // 7. Sắp xếp
    public void sortBygpa() {
        students.sort((u1, u2) ->
                Double.compare(u2.getgpa(), u1.getgpa()));
        System.out.println("Đã sắp xếp!");
        displayList();
    }
}