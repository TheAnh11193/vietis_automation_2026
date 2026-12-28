package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 4: class KÝ HỢP ĐỒNG PaymentMethod – Quét mã QR.
 * "implements PaymentMethod" = cam kết làm được mọi việc hợp đồng ghi
 * → BẮT BUỘC viết method pay. Xóa method pay đi → IntelliJ báo đỏ:
 *   "Class 'QrPayment' must ... implement abstract method 'pay(double)'".
 */
public class QrPayment implements PaymentMethod {

    @Override   // viết phần thân cho method mà hợp đồng yêu cầu
    public void pay(double amount) {
        System.out.println("Mở app ngân hàng, quét QR, chuyển " + amount + "$");
    }
}
