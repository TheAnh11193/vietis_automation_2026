package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 3: Kế thừa – class cha.
 * Phần chung của mọi trang: có URL và mở được.
 * Ví dụ minh họa, chỉ in ra màn hình; buổi 5 làm thật với Selenium.
 */
public class BasePage {

    // protected: class con dùng được
    protected String url;

    public BasePage(String url) {
        this.url = url;
    }

    public void open() {
        System.out.println("Mở trang: " + url);
    }
}
