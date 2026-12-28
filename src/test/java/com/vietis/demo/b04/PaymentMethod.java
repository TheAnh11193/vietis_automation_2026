package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 4: Interface – tính TRỪU TƯỢNG.
 *
 * Interface là BẢN HỢP ĐỒNG: chỉ ghi "phải làm được việc gì", KHÔNG ghi "làm thế nào".
 * Hợp đồng này ghi: "là một cách thanh toán thì phải trả được tiền: pay(amount)".
 *  - Method chỉ có tên + tham số, kết thúc bằng dấu ;  → KHÔNG có thân { }.
 *  - Không tạo object trực tiếp được: new PaymentMethod() → lỗi đỏ.
 *
 * Buổi 5 gặp lại: WebDriver là interface (hợp đồng "điều khiển được trình duyệt"),
 * ChromeDriver, FirefoxDriver là các class ký hợp đồng đó.
 */
public interface PaymentMethod {

    void pay(double amount);
}
