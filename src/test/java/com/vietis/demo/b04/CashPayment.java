package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 4: class KÝ HỢP ĐỒNG PaymentMethod – Tiền mặt.
 * "implements PaymentMethod" = cam kết làm được mọi việc hợp đồng ghi
 * → BẮT BUỘC viết method pay. Xóa method pay đi → IntelliJ báo đỏ:
 *   "Class 'CashPayment' must ... implement abstract method 'pay(double)'".
 */
public class CashPayment implements PaymentMethod {

    @Override   // viết phần thân cho method mà hợp đồng yêu cầu
    public void pay(double amount) {
        System.out.println("Trả " + amount + "$ bằng tiền mặt, nhận lại tiền thừa");
    }
}
