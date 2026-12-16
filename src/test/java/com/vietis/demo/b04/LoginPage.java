package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 3: Kế thừa – class con.
 * LoginPage có sẵn url và open() từ BasePage, chỉ viết thêm phần riêng.
 */
public class LoginPage extends BasePage {

    public LoginPage() {
        super("https://www.saucedemo.com");   // gọi constructor của class cha
    }

    public void login(String username, String password) {
        System.out.println("Nhập username: " + username);
        System.out.println("Nhập password: " + password);
        System.out.println("Bấm Login");
    }
}
