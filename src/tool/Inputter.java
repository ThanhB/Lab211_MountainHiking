/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tool;

import java.util.Scanner;

/**
 *
 * @author Admin
 */
public class Inputter {

    public static Scanner sc = new Scanner(System.in);

    // Nhập chuỗi cơ bản
    public static String getString(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    private static String getErrorMessageForPattern(String pattern) {
        if (pattern.equals(new Acceptable().STU_ID_VALID)) {
            return "Invalid student ID! Must start with CE, DE, HE, SE, or QE followed by 6 digits.";
        } else if (pattern.equals(new Acceptable().NAME_VALID)) {
            return "Invalid name! Name must be between 2-20 characters.";
        } else if (pattern.equals(new Acceptable().DOUBLE_VALID)) {
            return "Invalid number! Please enter a valid decimal number.";
        } else if (pattern.equals(new Acceptable().INTEGER_VALID)) {
            return "Invalid number! Please enter digits only.";
        } else if (pattern.equals(new Acceptable().PHONE_VALID)) {
            return "Invalid phone number! Must start with 0 followed by 9 more digits.";
        } else if (pattern.equals(new Acceptable().EMAIL_VALID)) {
            return "Invalid email! Please enter a valid email address (e.g., example@domain.com).";
        } else {
            return "Data is invalid! Please re-enter...";
        }
    }

    // Nhập và validate với regex (dùng cho Add mới)
    public static String inputAndLoop(String msg, String pattern) {
        String data;
        do {
            data = getString(msg);
            if (!Acceptable.isVaild(data, pattern)) {
                System.out.println(getErrorMessageForPattern(pattern));
            }
        } while (!Acceptable.isVaild(data, pattern));
        return data;
    }

    // Nhập số nguyên
    public static int getInt(String msg) {
        while (true) {
            try {
                String s = getString(msg);
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer, please try again!");
            }
        }
    }

    // Nhập range int
    public static int getIntInRange(String inputMsg, String errorMsg, int min, int max) {
        int n;
        do {
            n = getInt(inputMsg);
            if (n < min || n > max) {
                System.out.println(errorMsg + " Value must be between " + min + " and " + max);
            }
        } while (n < min || n > max);
        return n;
    }

    // Nhập số thực
    public static double getDouble(String msg) {
        while (true) {
            try {
                String s = getString(msg);
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, please try again!");
            }
        }
    }

    // Nhập option (dùng khi update: nếu bỏ trống thì giữ giá trị cũ)
    public static String inputOptional(String msg, String pattern, String oldValue) {
        String data = getString(msg + " (Enter to keep '" + oldValue + "'): ");
        if (data.isEmpty()) {
            return oldValue; // giữ nguyên nếu bỏ trống
        }
        while (!Acceptable.isVaild(data, pattern)) {
            System.out.println("Data is invalid!, Re-enter...");
            data = getString(msg + " (Enter to keep '" + oldValue + "'): ");
            if (data.isEmpty()) {
                return oldValue;
            }
        }
        ;
        return data;
    }
}
