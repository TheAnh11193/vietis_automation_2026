package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 3: Kế thừa – class CON thứ 2.
 */
public class Developer extends Employee {

    public Developer(String name, long salary) {
        super(name, salary);
    }

    public void writeCode() {
        System.out.println(name + " viết code");
    }

    @Override
    public void work() {
        System.out.println(name + " code tính năng, sửa bug");
    }
}
