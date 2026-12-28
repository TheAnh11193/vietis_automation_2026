package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 3: Kế thừa – class CON.
 * Tester KHÔNG viết lại name, salary, checkIn(), getInfo(): đã có từ Employee.
 * Chỉ viết thêm phần riêng của tester.
 */
public class Tester extends Employee {

    public Tester(String name, long salary) {
        // Employee cần name và salary mới tạo được
        // → Tester đưa 2 giá trị này cho cha bằng super(...)
        super(name, salary);
    }

    // Phần riêng: chỉ Tester có
    public void writeTestCase() {
        System.out.println(name + " viết test case");   // dùng được name vì là protected
    }

    // Mục 6 – NẠP CHỒNG (overloading): cùng tên writeTestCase, KHÁC tham số, cùng 1 class.
    // Java nhìn số lượng / kiểu tham số lúc gọi để chọn đúng bản.
    public void writeTestCase(String feature) {
        System.out.println(name + " viết test case cho chức năng " + feature);
    }

    public void writeTestCase(String feature, int count) {
        System.out.println(name + " viết " + count + " test case cho chức năng " + feature);
    }

    // public void writeTestCase(String module) { }
    // bỏ comment → ĐỎ: trùng với bản (String feature). Đổi TÊN tham số không tính là khác.

    // public String writeTestCase() { return ""; }
    // bỏ comment → ĐỎ: chỉ đổi kiểu trả về không tính là khác, tham số vẫn y hệt bản đầu.

    // Mục 5 – ghi đè: tester làm việc theo kiểu của tester
    @Override
    public void work() {
        System.out.println(name + " chạy test, log bug");
    }
}
