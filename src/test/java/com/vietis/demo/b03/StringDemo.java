package com.vietis.demo.b03;

/**
 * Buổi 3 – mục 3: Làm việc với String.
 * Mọi thứ đọc từ trang web (getText) đều là String.
 */
public class StringDemo {

    public static void main(String[] args) {
        // 1. Khoảng trắng thừa – lỗi rất hay gặp khi so sánh text
        String title = "  Products  ";
        System.out.println("[" + title + "] dài " + title.length() + " ký tự");  // 12
        System.out.println("[" + title.trim() + "]");                            // [Products]
        System.out.println(title.trim().toUpperCase());                          // PRODUCTS
        System.out.println(title.trim().toLowerCase());                          // products

        // 2. Kiểm tra và cắt chuỗi thông báo lỗi
        String error = "Epic sadface: Username is required";
        System.out.println(error.contains("Username is required"));   // true
        System.out.println(error.startsWith("Epic sadface"));         // true
        System.out.println(error.replace("Epic sadface: ", ""));      // Username is required

        // 3. Lấy giá tiền từ chuỗi "$29.99"
        String priceText = "$29.99";
        String number = priceText.substring(1);         // bỏ ký tự đầu
        double price = Double.parseDouble(number);
        System.out.println("Giá: " + price);            // 29.99

        // 4. So sánh String: luôn dùng equals, không dùng ==
        String expected = "Products";
        String actual = new String("Products");
        System.out.println("== : " + (expected == actual));        // false
        System.out.println("equals : " + expected.equals(actual)); // true
        System.out.println("equalsIgnoreCase : " + expected.equalsIgnoreCase("PRODUCTS")); // true

        // 5. Chuỗi rỗng
        String empty = "";
        System.out.println("Rỗng? " + empty.isEmpty());  // true
    }
}
