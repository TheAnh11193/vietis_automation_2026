package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 4: Interface.
 * Interface là "hợp đồng": chỉ nói phải làm gì, không nói làm thế nào.
 * Buổi 5 gặp lại: WebDriver là interface, ChromeDriver là class hiện thực.
 */
public interface Discount {

    double apply(double price);
}
