package com.vietis.demo.b04;

import java.util.ArrayList;
import java.util.List;

/**
 * Buổi 4 – Phần 2, mục 3c, 3d, 4: try/catch, throw, luyện tập findByName.
 */
public class ExceptionDemo {

    // Mục 4 – luyện tập trên lớp: tìm sản phẩm theo tên, không thấy thì báo lỗi
    public static Product findByName(List<Product> products, String name) {
        for (Product p : products) {
            if (p.getName().equals(name)) {
                return p;
            }
        }
        throw new IllegalArgumentException("Không có sản phẩm: " + name);
    }

    public static void main(String[] args) {
        // 3c. Bắt lỗi bằng try/catch: đổi "$29.99" sang số bị lỗi vì có ký tự $
        try {
            double price = Double.parseDouble("$29.99");
            System.out.println(price);
        } catch (NumberFormatException e) {
            System.out.println("Không đọc được giá: " + e.getMessage());
        }
        // Không đọc được giá: For input string: "$29.99"

        // 3d. Tự ném lỗi bằng throw (xem Product.setPrice)
        Product onesie = new Product("Sauce Labs Onesie", 7.99);
        try {
            onesie.setPrice(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());            // Lỗi: Giá không được âm: -1.0
        }

        // 4. findByName
        List<Product> products = new ArrayList<>();
        products.add(new Product("Sauce Labs Backpack", 29.99));
        products.add(onesie);

        System.out.println(findByName(products, "Sauce Labs Backpack"));   // tìm thấy
        try {
            findByName(products, "Laptop");
        } catch (IllegalArgumentException e) {
            System.out.println("Lỗi: " + e.getMessage());            // Lỗi: Không có sản phẩm: Laptop
        }

        System.out.println("Chương trình vẫn chạy tiếp vì lỗi đã được bắt");
    }
}
