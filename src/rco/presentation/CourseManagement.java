package rco.presentation;

import rco.business.CourseBusiness;

import java.util.Scanner;

public class CourseManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CourseBusiness service = CourseBusiness.getInstance();

        while (true) {
            System.out.println("**************QUẢN LÝ KHÓA HỌC***************");
            System.out.println("1. Hiện thị danh sách toàn bộ khóa học");
            System.out.println("2. Thêm mới khóa học");
            System.out.println("3. Cập nhật thông tin khóa học theo mã");
            System.out.println("4. Xóa khóa học theo mã");
            System.out.println("5. Tìm kiếm khóa học theo tên giảng viên");
            System.out.println("6. Lọc khóa học đang mở");
            System.out.println("7. Sắp xếp khóa học theo học phí giảm dần");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Nhập sai!");
                continue;
            }

            switch (choice) {
                case 1:
                    service.displayAll();
                    break;

                case 2:
                    do {
                        service.addCourse(sc);
                        System.out.print("Bạn có muốn thêm tiếp không? (Y/N): ");
                    } while (sc.nextLine().equalsIgnoreCase("Y"));
                    break;

                case 3:
                    System.out.print("Nhập mã khóa học cần cập nhật: ");
                    service.updateCourse(sc.nextLine(), sc);
                    break;

                case 4:
                    System.out.print("Nhập mã khóa học cần xóa: ");
                    service.deleteCourse(sc.nextLine());
                    break;

                case 5:
                    break;

                case 6:
                    break;

                case 7:
                    break;

                case 8:
                    System.out.println("Thoát chương trình!");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}