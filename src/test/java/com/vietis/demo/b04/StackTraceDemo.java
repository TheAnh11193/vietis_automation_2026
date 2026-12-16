package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 2, mục 3b: cố ý cho chương trình lỗi để tập đọc stack trace.
 *
 * Cách đọc:
 *  - Dòng đầu: LOẠI LỖI và LÝ DO (ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2)
 *  - Các dòng "at ...": VỊ TRÍ. Tìm dòng đầu tiên thuộc package com.vietis, bấm vào để nhảy tới code.
 */
public class StackTraceDemo {

    public static void main(String[] args) {
        String[] products = {"Backpack", "Bike Light"};
        System.out.println(products[0]);
        System.out.println(products[1]);
        printThird(products);
    }

    // Lỗi nằm trong method này → stack trace có 2 dòng "at": printThird và main
    private static void printThird(String[] products) {
        System.out.println(products[2]);   // mảng 2 phần tử, chỉ số cuối là 1
    }
}
