package com.vietis.ex03;

/**
 * Ex03 – Phần 2 (buổi 4), bài 1: class Product.
 *
 * HỌC VIÊN:
 *  1. Khai báo 2 field private: name (String) và price (double).
 *  2. Viết thân constructor, getter, setPrice, toString theo mô tả.
 *  Không đổi tên method, tham số, kiểu trả về.
 */
public class Product {

    // TODO: khai báo 2 field private

    public Product(String name, double price) {
        // TODO: gán giá trị cho 2 field
    }

    public String getName() {
        // TODO
        return null;
    }

    public double getPrice() {
        // TODO
        return 0;
    }

    /**
     * Giá âm → throw new IllegalArgumentException("Giá không được âm: " + price)
     */
    public void setPrice(double price) {
        // TODO
    }

    /**
     * Ví dụ: "Sauce Labs Backpack - $29.99"
     */
    @Override
    public String toString() {
        // TODO
        return null;
    }
}
