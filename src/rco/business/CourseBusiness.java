package rco.business;

import rco.entity.Course;

import java.util.*;

public class CourseBusiness {
    private static CourseBusiness instance;
    private List<Course> courses;

    private CourseBusiness() {
        courses = new ArrayList<>();
    }

    public static CourseBusiness getInstance() {
        if (instance == null) {
            instance = new CourseBusiness();
        }
        return instance;
    }

    // 1. Hiển thị danh sách
    public void displayAll() {
        if (courses.isEmpty()) {
            System.out.println("Danh sách rỗng");
            return;
        }

        System.out.printf("%-10s %-20s %-10s %-15s %-20s %-10s%n",
                "ID", "Tên", "Credit", "Học phí", "Giảng viên", "Trạng thái");

        courses.forEach(Course::displayData);
    }

    // 2. Thêm khóa học
    public void addCourse(Scanner sc) {
        Course c = new Course();

        while (true) {
            c.inputData(sc);

            boolean exists = courses.stream()
                    .anyMatch(x -> x.getCourseId().equals(c.getCourseId()));

            if (!exists) break;

            System.out.println("Mã bị trùng, nhập lại!");
        }

        courses.add(c);
        System.out.println("Thêm thành công!");
    }

    // 3. Cập nhật
    public void updateCourse(String id, Scanner sc) {
        Optional<Course> op = courses.stream()
                .filter(c -> c.getCourseId().equals(id))
                .findFirst();

        if (op.isEmpty()) {
            System.out.println("Mã khóa học không tồn tại");
            return;
        }

        Course c = op.get();

        System.out.print("Tên mới (Enter bỏ qua): ");
        String name = sc.nextLine();
        if (!name.isEmpty()) c.setCourseName(name);

        System.out.print("Credit (Enter bỏ qua): ");
        String cr = sc.nextLine();
        if (!cr.isEmpty()) c.setCredits(Integer.parseInt(cr));

        System.out.print("Học phí (Enter bỏ qua): ");
        String fee = sc.nextLine();
        if (!fee.isEmpty()) c.setTuitionFee(Double.parseDouble(fee));

        System.out.print("Giảng viên (Enter bỏ qua): ");
        String ins = sc.nextLine();
        if (!ins.isEmpty()) c.setInstructor(ins);

        System.out.print("Trạng thái (true/false, Enter bỏ qua): ");
        String st = sc.nextLine();
        if (!st.isEmpty()) c.setStatus(Boolean.parseBoolean(st));

        System.out.println("Cập nhật thành công!");
    }

    // 4. Xóa
    public void deleteCourse(String id) {
        boolean removed = courses.removeIf(c -> c.getCourseId().equals(id));

        if (removed) {
            System.out.println("Xóa thành công!");
        } else {
            System.out.println("Mã khóa học không tồn tại");
        }
    }
}