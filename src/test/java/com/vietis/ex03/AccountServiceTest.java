package com.vietis.ex03;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test cho AccountService. HỌC VIÊN KHÔNG SỬA FILE NÀY.
 */
@DisplayName("Ex03 – AccountService (đăng nhập giả lập saucedemo)")
class AccountServiceTest {

    private final AccountService service = new AccountService();

    @Test
    @DisplayName("Đăng nhập đúng")
    void loginOk() {
        assertEquals("OK", service.login("standard_user", "secret_sauce"));
        assertEquals("OK", service.login("problem_user", "secret_sauce"));
    }

    @Test
    @DisplayName("Tài khoản bị khóa")
    void locked() {
        assertEquals("User has been locked out", service.login("locked_out_user", "secret_sauce"));
    }

    @Test
    @DisplayName("Sai mật khẩu hoặc sai username")
    void wrongCredential() {
        assertEquals("Username and password do not match", service.login("standard_user", "abc"));
        assertEquals("Username and password do not match", service.login("abc", "secret_sauce"));
    }

    @Test
    @DisplayName("Để trống username hoặc password")
    void emptyField() {
        assertEquals("Username is required", service.login("", "secret_sauce"));
        assertEquals("Username is required", service.login(null, "secret_sauce"));
        assertEquals("Password is required", service.login("standard_user", ""));
    }
}
