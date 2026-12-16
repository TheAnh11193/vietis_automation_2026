package com.vietis.ex03;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test cho BasicExercises. HỌC VIÊN KHÔNG SỬA FILE NÀY.
 */
@DisplayName("Ex03 – Bài tập lập trình cơ bản")
class BasicExercisesTest {

    // So sánh số thực luôn có sai số cho phép
    private static final double DELTA = 0.001;

    @Test
    @DisplayName("Bài 1: 29.99 x 2 = 59.98")
    void calcAmount() {
        assertEquals(59.98, BasicExercises.calcAmount(29.99, 2), DELTA);
        assertEquals(0.0, BasicExercises.calcAmount(9.99, 0), DELTA);
    }

    @Test
    @DisplayName("Bài 2: xếp loại theo điểm")
    void grade() {
        assertEquals("Giỏi", BasicExercises.grade(8));
        assertEquals("Khá", BasicExercises.grade(7.9));
        assertEquals("Khá", BasicExercises.grade(6.5));
        assertEquals("Trung bình", BasicExercises.grade(5));
        assertEquals("Yếu", BasicExercises.grade(4.9));
        assertEquals("Không hợp lệ", BasicExercises.grade(11));
        assertEquals("Không hợp lệ", BasicExercises.grade(-1));
    }

    @Test
    @DisplayName("Bài 3: tổng và giá lớn nhất của 6 sản phẩm saucedemo")
    void sumAndMax() {
        double[] prices = {29.99, 9.99, 15.99, 49.99, 7.99, 15.99};
        assertEquals(129.94, BasicExercises.sum(prices), DELTA);
        assertEquals(49.99, BasicExercises.max(prices), DELTA);
    }

    @Test
    @DisplayName("Bài 4: kiểm tra email")
    void isValidEmail() {
        assertTrue(BasicExercises.isValidEmail("an@vietis.com"));
        assertFalse(BasicExercises.isValidEmail("anvietis.com"));
        assertFalse(BasicExercises.isValidEmail("an@vietis"));
        assertFalse(BasicExercises.isValidEmail("@vietis.com"));
        assertFalse(BasicExercises.isValidEmail("an@.com"));
        assertFalse(BasicExercises.isValidEmail(""));
        assertFalse(BasicExercises.isValidEmail(null));
    }
}
