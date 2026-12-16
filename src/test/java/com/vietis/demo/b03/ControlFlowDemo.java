package com.vietis.demo.b03;

/**
 * Buổi 3 – mục 4: Điều kiện và vòng lặp.
 */
public class ControlFlowDemo {

    public static void main(String[] args) {
        // 1. if / else if / else
        double price = 29.99;
        if (price > 40) {
            System.out.println("Sản phẩm đắt");
        } else if (price > 20) {
            System.out.println("Sản phẩm trung bình");
        } else {
            System.out.println("Sản phẩm rẻ");
        }

        // 2. Toán tử logic: && (và), || (hoặc), ! (phủ định)
        String username = "standard_user";
        String password = "";
        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("Thiếu username hoặc password");
        }
        boolean canLogin = !username.isEmpty() && !password.isEmpty();
        System.out.println("Đăng nhập được? " + canLogin);

        // 3. Mảng + for có chỉ số: cần biết vị trí
        String[] products = {"Backpack", "Bike Light", "Bolt T-Shirt"};
        System.out.println("Số sản phẩm: " + products.length);
        for (int i = 0; i < products.length; i++) {
            System.out.println((i + 1) + ". " + products[i]);
        }
        // Câu hỏi cho lớp: mảng 3 phần tử thì chỉ số cuối là mấy? (2)

        // 4. for-each: chỉ cần lấy từng phần tử
        double[] prices = {29.99, 9.99, 15.99};
        double total = 0;
        for (double p : prices) {
            total += p;
        }
        System.out.println("Tổng tiền: " + total);

        // 5. while: lặp khi điều kiện còn đúng (ví dụ thử lại khi test lỗi)
        int retry = 0;
        while (retry < 3) {
            System.out.println("Thử đăng nhập lần " + (retry + 1));
            retry++;
        }
    }
}
