package com.vietis.ex03;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Test cho Product và Cart. HỌC VIÊN KHÔNG SỬA FILE NÀY.
 */
@DisplayName("Ex03 – Product và Cart")
class CartTest {

    private static final double DELTA = 0.001;

    @Test
    @DisplayName("Product: getter và toString")
    void product() {
        Product p = new Product("Sauce Labs Backpack", 29.99);
        assertEquals("Sauce Labs Backpack", p.getName());
        assertEquals(29.99, p.getPrice(), DELTA);
        assertEquals("Sauce Labs Backpack - $29.99", p.toString());
    }

    @Test
    @DisplayName("Product: đổi giá hợp lệ")
    void setPrice() {
        Product p = new Product("Sauce Labs Onesie", 7.99);
        p.setPrice(9.99);
        assertEquals(9.99, p.getPrice(), DELTA);
    }

    @Test
    @DisplayName("Product: không cho đặt giá âm")
    void negativePrice() {
        Product p = new Product("Sauce Labs Onesie", 7.99);
        assertThrows(IllegalArgumentException.class, () -> p.setPrice(-1));
    }

    @Test
    @DisplayName("Cart: 2 sản phẩm, tổng 45.98, đắt nhất là Backpack")
    void total() {
        Cart cart = new Cart();
        cart.add(new Product("Sauce Labs Backpack", 29.99));
        cart.add(new Product("Sauce Labs Bolt T-Shirt", 15.99));
        assertEquals(2, cart.count());
        assertEquals(45.98, cart.total(), DELTA);
        assertEquals("Sauce Labs Backpack", cart.mostExpensive().getName());
    }

    @Test
    @DisplayName("Cart: giỏ rỗng có tổng 0, không có sản phẩm đắt nhất")
    void emptyCart() {
        Cart cart = new Cart();
        assertEquals(0, cart.count());
        assertEquals(0.0, cart.total(), DELTA);
        assertThrows(IllegalStateException.class, () -> cart.mostExpensive());
    }
}
