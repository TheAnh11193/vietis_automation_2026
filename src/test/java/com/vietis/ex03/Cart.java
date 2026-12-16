package com.vietis.ex03;

/**
 * Ex03 – Phần 2 (buổi 4), bài 2: giỏ hàng.
 *
 * HỌC VIÊN:
 *  1. Khai báo field private: một ArrayList<Product> tên items.
 *     (cần import java.util.ArrayList và java.util.List – IntelliJ gợi ý bằng Alt + Enter)
 *  2. Viết thân các method theo mô tả.
 *  Không đổi tên method, tham số, kiểu trả về.
 */
public class Cart {

    // TODO: khai báo danh sách sản phẩm

    /** Thêm sản phẩm vào giỏ. */
    public void add(Product product) {
        // TODO
    }

    /** Số sản phẩm trong giỏ. */
    public int count() {
        // TODO
        return 0;
    }

    /** Tổng tiền, làm tròn 2 chữ số thập phân. Giỏ rỗng → 0. */
    public double total() {
        // TODO
        return 0;
    }

    /** Sản phẩm đắt nhất. Giỏ rỗng → throw new IllegalStateException("Giỏ hàng đang rỗng") */
    public Product mostExpensive() {
        // TODO
        return null;
    }
}
