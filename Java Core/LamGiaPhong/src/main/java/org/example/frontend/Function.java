package org.example.frontend;

import org.example.backend.common.StringCommon;
import org.example.backend.controller.AccountController;
import org.example.backend.controller.LecturerController;
import org.example.backend.controller.MajorController;
import org.example.backend.controller.StudentController;
import org.example.entity.Account;
import org.example.entity.Major;
import org.example.entity.Student;
import org.example.utils.ScannerUtils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Function {
    private StudentController studentController;
    private LecturerController lecturerController;
    private MajorController majorController;
    private AccountController accountController;
    private Scanner sc;

    public Function() {
        this.studentController = new StudentController();
        this.lecturerController = new LecturerController();
        this.majorController = new MajorController();
        this.accountController = new AccountController();
        this.sc = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            login();
        }
    }

    public void login() {
        System.out.println("\n==================================== HỆ THỐNG ĐĂNG NHẬP ====================================");
        Account loggedInAccount = null;

        while (loggedInAccount == null) {
            String email = ScannerUtils.inputEmail("Nhập email tài khoản: ");
            String password = ScannerUtils.inputString("Nhập mật khẩu: ");
            loggedInAccount = accountController.login(email, password);

            if (loggedInAccount != null) {
                System.out.println("\nĐăng nhập thành công! Xin chào, " + loggedInAccount.getFullName());
            } else {
                System.err.println("Email hoặc mật khẩu không chính xác! Hãy thử lại.\n");
            }
        }
        menu();
    }

    public void menu() {
        while(true) {
            System.out.println("\n========= MỜI CHỌN CHỨC NĂNG =========");
            System.out.println("1. Xem danh sách thông tin sinh viên");
            System.out.println("2. Thêm sinh viên mới");
            System.out.println("3. Cập nhật chuyên ngành cho sinh viên");
            System.out.println("4. Xóa sinh viên theo ID");
            System.out.println("5. Tìm kiếm sinh viên theo chuyên ngành");
            System.out.println("6. Tìm kiếm giảng viên theo ID");
            System.out.println("7. Chức năng kiểm tra Password");
            System.out.println("8. Exit");
            System.out.print("Lựa chọn của bạn: ");

            String choice = sc.nextLine();
            switch(choice) {
                case "1":
                    showAllStudent();
                    break;
                case "2":
                    addNewStudent();
                    break;
                case "3":
                    updateMajorForStudent();
                    break;
                case "4":
                    deleteStudentByStudentId();
                    break;
                case "5":
                    searchStudentByMajor();
                    break;
                case "6":
                    searchLecturerByMajor();
                    break;
                case "7":
                    checkPassword();
                    break;
                case "8":
                    return;
                default:
                    System.out.println("Nhập sai hãy nhập lại!");
            }
        }
    }

    private void checkPassword() {
        System.out.println("\n====================================== KIỂM TRA MẬT KHẨU =======================================");
        System.out.println("Yêu cầu mật khẩu:");
        System.out.println("- Độ dài từ 8 đến 20 ký tự.");
        System.out.println("- Chứa ít nhất 1 chữ cái in hoa (A-Z).");
        System.out.println("- Chứa ít nhất 1 chữ cái thường (a-z).");
        System.out.println("- Chứa ít nhất 1 chữ số (0-9).");
        System.out.println("- Chứa ít nhất 1 ký tự đặc biệt trong: @#$%^&+!");
        System.out.println("- Không được chứa khoảng trắng.");

        String password = ScannerUtils.inputString("\nNhập mật khẩu cần kiểm tra: ");
        boolean isValid = true;
        System.out.println("\n--- Kết quả kiểm tra ---");

        if (password.length() < 8 || password.length() > 20) {
            System.out.println("Thiếu: Độ dài phải từ 8 đến 20 ký tự (Hiện tại: " + password.length() + " ký tự).");
            isValid = false;
        }

        if (password.contains(" ")) {
            System.out.println("Lỗi: Mật khẩu không được chứa khoảng trắng.");
            isValid = false;
        }

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        String specialChars = "@#$%^&+!";

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isLowerCase(c)) {
                hasLower = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (specialChars.indexOf(c) != -1) {
                hasSpecial = true;
            }
        }

        if (!hasUpper) {
            System.out.println("Thiếu: Ít nhất 1 chữ cái in hoa (A-Z).");
            isValid = false;
        }
        if (!hasLower) {
            System.out.println("Thiếu: Ít nhất 1 chữ cái thường (a-z).");
            isValid = false;
        }
        if (!hasDigit) {
            System.out.println("Thiếu: Ít nhất 1 chữ số (0-9).");
            isValid = false;
        }
        if (!hasSpecial) {
            System.out.println("Thiếu: Ít nhất 1 ký tự đặc biệt trong [@#$%^&+!].");
            isValid = false;
        }

        if (isValid) {
            System.out.println("\nMật khẩu HỢP LỆ.");
        } else {
            System.out.println("\nMật khẩu KHÔNG HỢP LỆ!");
        }
    }

    private void searchLecturerByMajor() {
    }

    private void searchStudentByMajor() {
        System.out.println("\n================================= TÌM KIẾM SINH VIÊN THEO CHUYÊN NGÀNH =================================");
        Major selectedMajor = inputAndValidateMajorByName();
        List<Student> students = studentController.findByMajorName(selectedMajor.getMajorName());

        if (students.isEmpty()) {
            System.out.println("\nKhông tìm thấy sinh viên nào thuộc chuyên ngành: " + selectedMajor.getMajorName());
        } else {
            System.out.println("\n======================================== DANH SÁCH SINH VIÊN " + selectedMajor.getMajorName().toUpperCase() + " ========================================");
            printListStudent(students);
        }
    }

    private void deleteStudentByStudentId() {
        System.out.println("\n====================================== XÓA SINH VIÊN THEO ID =======================================");
        Student targetStudent = inputAndValidateStudent("xóa");

        if (studentController.deleteById(targetStudent.getStudentId())) {
            System.out.println("Xóa sinh viên thành công!");
        } else {
            System.out.println("Xóa sinh viên thất bại!");
        }

    }

    private void updateMajorForStudent() {
        System.out.println("\n================================= CẬP NHẬT CHUYÊN NGÀNH SINH VIÊN ===================================");
        Student targetStudent = inputAndValidateStudent("cập nhật chuyên ngành");
        Major newMajor = inputAndValidateMajor();

        if (studentController.updateMajor(targetStudent.getStudentId(), newMajor.getMajorId())) {
            System.out.println("Cập nhật chuyên ngành thành công!");
        } else {
            System.out.println("Cập nhật chuyên ngành thất bại!");
        }
    }

    private void addNewStudent() {
        System.out.println("\n==== THÊM MỚI SINH VIÊN ====");
        String fullName = ScannerUtils.inputString("Nhập họ tên sinh viên: ");

        String email;
        while (true) {
            email = ScannerUtils.inputEmail("Nhập Email sinh viên: ");
            if (studentController.existsByEmail(email)) {
                System.err.println("Email này đã tồn tại! Hãy nhập lại.");
            } else {
                break;
            }
        }

        LocalDate dob = ScannerUtils.inputDate("Nhập ngày sinh (yyyy-MM-dd):");
        Major major = inputAndValidateMajor();

        Student student = new Student(0, fullName, email, dob, major);
        if (studentController.create(student)) {
            System.out.println("Thêm mới sinh viên thành công!");
        } else {
            System.out.println("Thêm mới sinh viên thất bại!");
        }
    }

    private void showAllStudent() {
        System.out.println("\n======================================== DANH SÁCH SINH VIÊN ========================================");
        printListStudent(studentController.findAll());
    }

    private void printListStudent(List<Student> students) {
        System.out.println("+-----+-------------------------+-------------------------+---------------+-------------------------+");
        System.out.printf("|%-5s|%-25s|%-25s|%-15s|%-25s|\n", "ID", "Họ Tên", "Email", "Ngày Sinh", "Chuyên Ngành");
        System.out.println("+-----+-------------------------+-------------------------+---------------+-------------------------+");
        for (Student s : students) {
            String majorName = (s.getMajor() != null) ? (s.getMajor().getMajorName()) : "";
            System.out.printf("|%-5s|%-25s|%-25s|%-15s|%-25s|\n",
                    s.getStudentId(), s.getFullName(), s.getEmail(), s.getDateOfBirth(), majorName);
        }
        System.out.println("+-----+-------------------------+-------------------------+---------------+-------------------------+");
    }

    private Major inputAndValidateMajorByName() {
        List<Major> listMajors = majorController.findAll();
        System.out.println("\n+-----+-------------------------+");
        System.out.printf("|%-5s|%-25s|\n", "ID", "Tên Chuyên Ngành");
        System.out.println("+-----+-------------------------+");
        for (Major m : listMajors) {
            System.out.printf("|%-5d|%-25s|\n", m.getMajorId(), m.getMajorName());
        }
        System.out.println("+-----+-------------------------+");

        Major selectedMajor = null;
        while (true) {
            String majorNameInput = ScannerUtils.inputString("Nhập tên chuyên ngành: ");
            selectedMajor = majorController.findByName(majorNameInput);

            if (selectedMajor != null) {
                System.out.println("Đã chọn chuyên ngành: " + selectedMajor.getMajorName());
                break;
            } else {
                System.err.println("Tên chuyên ngành không tồn tại! Hãy nhập lại đúng tên trong danh sách.");
            }
        }
        return selectedMajor;
    }

    private Major inputAndValidateMajor() {
        List<Major> listMajors = majorController.findAll();
        System.out.println("\n+-----+-------------------------+");
        System.out.printf("|%-5s|%-25s|\n", "ID", "Tên Chuyên Ngành");
        System.out.println("+-----+-------------------------+");
        for (Major m : listMajors) {
            System.out.printf("|%-5d|%-25s|\n", m.getMajorId(), m.getMajorName());
        }
        System.out.println("+-----+-------------------------+");

        Major selectedMajor = null;
        while (true) {
            int majorId = ScannerUtils.inputPositiveInt("Nhập ID chuyên ngành: ");
            selectedMajor = majorController.findById(majorId);

            if (selectedMajor != null) {
                System.out.println("Đã chọn chuyên ngành: " + selectedMajor.getMajorName());
                break;
            } else {
                System.err.println("ID chuyên ngành không tồn tại trong hệ thống! Hãy chọn lại.");
            }
        }
        return selectedMajor;
    }

    private Student inputAndValidateStudent(String actionTitle) {
        System.out.println("\n======================================== DANH SÁCH SINH VIÊN ========================================");
        List<Student> students = studentController.findAll();

        if (students.isEmpty()) {
            System.out.println("Danh sách sinh viên hiện đang trống!");
            return null;
        }
        printListStudent(students);

        Student targetStudent = null;
        while (true) {
            int studentId = ScannerUtils.inputPositiveInt("\nNhập ID sinh viên cần " + actionTitle + ": ");
            targetStudent = studentController.findById(studentId);

            if (targetStudent != null) {
                System.out.println("Đã chọn sinh viên: " + targetStudent.getFullName());
                break;
            } else {
                System.err.println("ID sinh viên không tồn tại trong hệ thống! Hãy nhập lại.");
            }
        }
        return targetStudent;
    }
}
