package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 5c: class con KHÔNG ghi đè work().
 * Gọi work() trên Intern → Java không thấy work() trong Intern
 * → đi lên class cha Employee tìm → chạy bản của Employee: "... làm việc".
 */
public class Intern extends Employee {

    public Intern(String name, long salary) {
        super(name, salary);
    }

    public void learn() {
        System.out.println(name + " học việc");
    }
}
