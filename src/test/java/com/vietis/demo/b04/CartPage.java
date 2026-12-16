package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 3: câu hỏi cho lớp
 * "Thêm CartPage có cần viết lại open() không?" → Không, đã kế thừa.
 */
public class CartPage extends BasePage {

    public CartPage() {
        super("https://www.saucedemo.com/cart.html");
    }

    public void checkout() {
        System.out.println("Bấm Checkout");
    }
}
