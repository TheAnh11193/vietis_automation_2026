package com.vietis.demo.b04;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Buổi 4 – Phần 2, mục 1–2: ArrayList và HashMap.
 */
public class CollectionsDemo {

    public static void main(String[] args) {
        // 1. ArrayList: thêm bớt thoải mái, không cần biết trước số phần tử
        List<String> cart = new ArrayList<>();
        cart.add("Sauce Labs Backpack");
        cart.add("Sauce Labs Bike Light");

        System.out.println(cart.size());                          // 2
        System.out.println(cart.get(0));                          // Sauce Labs Backpack
        System.out.println(cart.contains("Sauce Labs Onesie"));   // false

        cart.remove("Sauce Labs Bike Light");
        System.out.println(cart);                                 // [Sauce Labs Backpack]

        // List chứa object
        List<Product> products = new ArrayList<>();
        products.add(new Product("Sauce Labs Backpack", 29.99));
        products.add(new Product("Sauce Labs Bolt T-Shirt", 15.99));

        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        System.out.println("Tổng: " + total);

        // 2. HashMap: lưu cặp khóa → giá trị, tra cứu theo khóa
        Map<String, String> accounts = new HashMap<>();
        accounts.put("standard_user", "secret_sauce");
        accounts.put("locked_out_user", "secret_sauce");

        System.out.println(accounts.get("standard_user"));        // secret_sauce
        System.out.println(accounts.get("abc"));                  // null – không báo lỗi!
        System.out.println(accounts.containsKey("abc"));          // false

        for (Map.Entry<String, String> entry : accounts.entrySet()) {
            System.out.println(entry.getKey() + " / " + entry.getValue());
        }
    }
}
