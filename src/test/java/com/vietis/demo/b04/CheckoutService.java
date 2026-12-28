package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 4: VÌ SAO cần interface.
 * Quầy thanh toán chỉ biết "đây là một PaymentMethod" và gọi pay().
 * Không cần biết khách trả tiền mặt, thẻ hay QR.
 * Thêm cách thanh toán mới (ví dụ ví điện tử): chỉ viết class mới implements PaymentMethod,
 * class CheckoutService này KHÔNG phải sửa một dòng nào.
 */
public class CheckoutService {

    public void checkout(double total, PaymentMethod method) {
        System.out.println("Tổng tiền: " + total + "$");
        method.pay(total);   // object thật là gì thì chạy pay() của object đó
        System.out.println("Thanh toán xong");
    }
}
