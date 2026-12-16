package com.vietis.demo.b04;

/**
 * Buổi 4 – Phần 1, mục 4: class hiện thực interface Discount.
 */
public class TenPercentOff implements Discount {

    @Override
    public double apply(double price) {
        return price * 0.9;
    }
}
