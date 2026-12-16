package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 1–2: class, object, constructor, đóng gói.
 * Phần 2, mục 3d: setPrice đổi từ println sang throw exception.
 */
public class Product {

    // Đóng gói: field để private, bên ngoài không gán trực tiếp được
    private String name;
    private double price;

    // Constructor: chạy khi gọi new Product(...)
    public Product(String name, double price) {
        this.name = name;     // this.name là field, name là tham số
        this.price = price;
    }

    // Getter: cho phép đọc
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    // Setter có kiểm tra dữ liệu
    public void setPrice(double price) {
        // Phiên bản phần 1 (chưa học exception):
        // if (price < 0) {
        //     System.out.println("Giá không hợp lệ: " + price);
        //     return;
        // }

        // Phiên bản phần 2: ném lỗi để dừng ngay, nói rõ lý do
        if (price < 0) {
            throw new IllegalArgumentException("Giá không được âm: " + price);
        }
        this.price = price;
    }

    @Override
    public String toString() {
        return name + " - $" + price;
    }
}
