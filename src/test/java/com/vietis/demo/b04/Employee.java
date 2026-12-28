package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 3: Kế thừa – ví dụ đời thường, class CHA.
 * Mọi nhân viên trong công ty đều có: tên, lương, chấm công, làm việc.
 */
public class Employee {

    // protected: class con (Tester, Developer) dùng được
    protected String name;
    protected long salary;

    public Employee(String name, long salary) {
        this.name = name;
        this.salary = salary;
    }

    public void checkIn() {
        System.out.println(name + " chấm công lúc 8:00");
    }

    public void work() {
        System.out.println(name + " làm việc");
    }

    public String getInfo() {
        return name + " - lương " + salary;
    }
}
