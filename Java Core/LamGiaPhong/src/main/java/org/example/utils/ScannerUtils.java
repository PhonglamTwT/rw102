package org.example.utils;

import org.example.backend.common.StringCommon;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Objects;
import java.util.Scanner;

public class ScannerUtils {
    private static Scanner sc = new Scanner(System.in);

    public static String inputString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                System.err.println("Xin hãy nhập một chuỗi! Hãy nhập lại.");
            } else {
                return input;
            }
        }
    }

    public static int inputInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.err.println("Xin hãy nhập số nguyên! Hãy nhập lại.");
            }
        }
    }

    public static int inputPositiveInt(String prompt) {
        while (true) {
            int value = inputInt(prompt);
            if (value > 0) {
                return value;
            }
            System.err.println("Giá trị phải lớn hơn 0! Hãy nhập lại.");
        }
    }

    public static double inputDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.err.println("Dữ liệu phải là số thực! Hãy nhập lại.");
            }
        }
    }

    public static String inputEmail(String prompt) {
        while (true) {
            String email = inputString(prompt);
            if (!email.matches(StringCommon.EMAIL_REGEX)) {
                System.err.println("Email không đúng định dạng! Hãy nhập lại.");
            } else {
                return email;
            }
        }
    }

    public static LocalDate inputDate(String prompt) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        while (true) {
            try {
                String dateStr = inputString(prompt);
                return LocalDate.parse(dateStr, formatter);
            } catch (Exception e) {
                System.err.println("Ngày tháng không hợp lệ hoặc sai định dạng! Hãy nhập lại theo đúng định dạng yyyy-MM-dd");
            }
        }
    }
}
