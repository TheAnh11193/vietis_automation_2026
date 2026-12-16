package com.vietis.demo.b03;

/**
 * Buổi 3 – mục 5: Method.
 * Viết một lần, dùng nhiều lần.
 */
public class PriceCalculator {

    // kiểu trả về   tên method     tham số
    public static double calcAmount(double price, int quantity) {
        return price * quantity;
    }

    // Method có điều kiện bên trong
    public static boolean isFreeShipping(double total) {
        return total >= 50;
    }

    // void: không trả về gì, chỉ làm một việc
    public static void printLine(String text) {
        System.out.println("=== " + text + " ===");
    }

    public static void main(String[] args) {
        double amount = calcAmount(9.99, 2);
        printLine("Thành tiền: " + amount);                      // === Thành tiền: 19.98 ===

        double total = calcAmount(29.99, 2);
        printLine("Miễn phí ship? " + isFreeShipping(total));    // === Miễn phí ship? true ===

        // Gọi lại nhiều lần, không phải viết lại công thức
        printLine("Backpack x3: " + calcAmount(29.99, 3));
    }
}
