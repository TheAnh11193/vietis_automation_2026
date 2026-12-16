package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1: chạy thử các ví dụ OOP (mục 1–4).
 */
public class OopDemo {

    public static void main(String[] args) {
        // 1. Class và object: 1 class, nhiều object
        Product backpack = new Product("Sauce Labs Backpack", 29.99);
        Product light = new Product("Sauce Labs Bike Light", 9.99);
        System.out.println(backpack);   // Sauce Labs Backpack - $29.99
        System.out.println(light);      // Sauce Labs Bike Light - $9.99

        // 2. Đóng gói: đọc qua getter, sửa qua setter
        // backpack.price = -100;       // bỏ comment sẽ báo lỗi: price là private
        System.out.println("Giá cũ: " + backpack.getPrice());
        backpack.setPrice(24.99);
        System.out.println("Giá mới: " + backpack.getPrice());

        // 3. Kế thừa: LoginPage và CartPage dùng open() của BasePage
        LoginPage loginPage = new LoginPage();
        loginPage.open();                                  // kế thừa từ BasePage
        loginPage.login("standard_user", "secret_sauce");  // riêng của LoginPage

        CartPage cartPage = new CartPage();
        cartPage.open();                                   // không phải viết lại
        cartPage.checkout();

        // 4. Interface: biến kiểu interface, object kiểu class hiện thực
        Discount discount = new TenPercentOff();
        System.out.println("Giảm 10% của 100: " + discount.apply(100));   // 90.0
        // Giống buổi 5: WebDriver driver = new ChromeDriver();
    }
}
