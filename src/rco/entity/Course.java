package rco.entity;

import java.sql.SQLOutput;

// status có 2 trang thái true: đã mở và false: đã đóng
public class Course {
    private String courseId;
    private String courseName;
    private int credits;
    private double tuitionFee;
    private String instructor;
    private boolean status;

    public Course() {
    }

    public Course(String courseId, String courseName, int credits, double tuitionFee, String instructor, boolean status) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.credits = credits;
        this.tuitionFee = tuitionFee;
        this.instructor = instructor;
        this.status = status;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public double getTuitionFee() {
        return tuitionFee;
    }

    public void setTuitionFee(double tuitionFee) {
        this.tuitionFee = tuitionFee;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    //inputData (Scanner scanner) để nhập đầy đủ thông tin khóa học từ bàn phím.Có validate dữ liệu sai nhập lại
    public void inputData(java.util.Scanner scanner) {
        System.out.print("Nhập mã khóa học: ");
        courseId = scanner.nextLine();

        System.out.print("Nhập tên khóa học: ");
        courseName = scanner.nextLine();

        while (true) {
            System.out.print("Nhập số tín chỉ: ");
            try {
                credits = Integer.parseInt(scanner.nextLine());
                if (credits > 0) {
                    break;
                } else {
                    System.out.println("Số tín chỉ phải lớn hơn 0. Vui lòng nhập lại.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Dữ liệu không hợp lệ. Vui lòng nhập lại.");
            }
        }

        while (true) {
            System.out.print("Nhập học phí: ");
            try {
                tuitionFee = Double.parseDouble(scanner.nextLine());
                if (tuitionFee >= 0) {
                    break;
                } else {
                    System.out.println("Học phí phải lớn hơn hoặc bằng 0. Vui lòng nhập lại.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Dữ liệu không hợp lệ. Vui lòng nhập lại.");
            }
        }

        System.out.print("Nhập tên giảng viên: ");
        instructor = scanner.nextLine();

        while (true) {
            System.out.print("Nhập trạng thái khóa học (true/false): ");
            String statusInput = scanner.nextLine();
            if (statusInput.equalsIgnoreCase("true")) {
                status = true;
                break;
            } else if (statusInput.equalsIgnoreCase("false")) {
                status = false;
                break;
            } else {
                System.out.println("Dữ liệu không hợp lệ. Vui lòng nhập lại.");
            }
        }
    }

    // displayData() để hiển thị thông tin khóa học dưới dạng bảng rõ ràng
    public void displayData() {
        System.out.printf("%-10s %-20s %-10d %-15.2f %-20s %-10s%n",
                courseId, courseName, credits, tuitionFee, instructor, status ? "Mở" : "Đóng");
    }
}
