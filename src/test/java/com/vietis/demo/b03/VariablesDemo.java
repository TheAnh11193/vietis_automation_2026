package com.vietis.demo.b03;

/**
 * Buổi 3 – mục 2: Biến và kiểu dữ liệu.
 */
public class VariablesDemo {

    public static void main(String[] args) {
        // 1. Năm kiểu dữ liệu hay dùng khi viết test
        String username = "standard_user";   // chữ
        String password = "secret_sauce";
        int quantity = 2;                     // số nguyên
        double price = 29.99;                 // số thực
        boolean isLoggedIn = false;           // đúng / sai
        char grade = 'A';                     // một ký tự

        System.out.println("Đăng nhập bằng: " + username + " / " + password);
        System.out.println("Đã đăng nhập chưa? " + isLoggedIn);
        System.out.println("Xếp loại: " + grade);

        // 2. Phép tính
        System.out.println("Thành tiền: " + price * quantity);   // 59.98

        // 3. Ép kiểu: double -> int bị mất phần lẻ
        int whole = (int) price;
        System.out.println("Ép kiểu 29.99 sang int: " + whole);  // 29

        // 4. Câu hỏi cho lớp: 10 / 4 ra bao nhiêu?
        double a = 10 / 4;      // chia 2 số nguyên -> 2, rồi mới đổi sang 2.0
        double b = 10 / 4.0;    // có một số thực -> 2.5
        System.out.println("10 / 4   = " + a);
        System.out.println("10 / 4.0 = " + b);

        // 5. Hằng số: dùng final, viết hoa, không đổi được giá trị
        final String BASE_URL = "https://www.saucedemo.com";
        System.out.println("Trang test: " + BASE_URL);
        // BASE_URL = "abc";   // bỏ comment dòng này sẽ báo lỗi biên dịch

        // 6. Đổi giá trị biến
        isLoggedIn = true;
        System.out.println("Sau khi đăng nhập: " + isLoggedIn);
    }
}
