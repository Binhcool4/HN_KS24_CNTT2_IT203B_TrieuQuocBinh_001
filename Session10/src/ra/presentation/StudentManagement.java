package ra.presentation;

import ra.business.StudentBusiness;
import ra.entity.Student;

import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentBusiness business = StudentBusiness.getInstance();

        int choice = 0;

        do {
            System.out.println("\n********************* QUẢN LÝ SINH VIÊN *********************");
            System.out.println("1. Hiển thị danh sách toàn bộ sinh viên");
            System.out.println("2. Thêm sinh viên");
            System.out.println("3. Cập nhật thông tin sinh viên theo mã sinh viên");
            System.out.println("4. Xóa sinh viên theo mã sinh viên");
            System.out.println("5. Tìm kiếm sinh viên theo tên");
            System.out.println("6. Lọc danh sách sinh viên Giỏi");
            System.out.println("7. Sắp xếp danh sách sinh viên giảm dần theo điểm");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Nhập sai!");
                continue;
            }

            switch (choice) {
                case 1:
                    business.displayList();
                    break;

                case 2:
                    Student student = new Student();
                    student.inputData(scanner, business.getUsers());
                    business.addUser(student);
                    break;

                case 3:
                    System.out.print("Nhập ID cần sửa: ");
                    business.updateUser(scanner.nextLine(), scanner);
                    break;

                case 4:
                    System.out.print("Nhập ID cần xóa: ");
                    business.deleteUser(scanner.nextLine());
                    break;

                case 5:
                    System.out.print("Nhập tên cần tìm: ");
                    business.searchByName(scanner.nextLine());
                    break;

                case 6:
                    System.out.println("Đang phát triển :)");
                    break;

                case 7:
                    business.sortBygpa();
                    break;

                case 8:
                    System.out.println("Thoát!");
                    break;

                default:
                    System.out.println("Chọn sai!");
            }

        } while (choice != 8);
    }
}