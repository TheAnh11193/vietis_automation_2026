package com.vietis.ex03;

/**
 * Ex03 – Phần 2 (buổi 4), bài 3: đăng nhập giả lập theo saucedemo.
 *
 * HỌC VIÊN:
 *  1. Khai báo field private: một HashMap<String, String> tên accounts (username → password).
 *  2. Trong constructor, thêm 3 tài khoản: standard_user, locked_out_user, problem_user
 *     (cùng mật khẩu secret_sauce).
 *  3. Viết thân method login theo bảng kết quả.
 *  Không đổi tên method, tham số, kiểu trả về.
 *
 * Bảng kết quả login(username, password):
 *  - username rỗng hoặc null                 → "Username is required"
 *  - password rỗng hoặc null                 → "Password is required"
 *  - sai username hoặc sai password          → "Username and password do not match"
 *  - đúng nhưng là locked_out_user           → "User has been locked out"
 *  - đúng                                    → "OK"
 */
public class AccountService {

    // TODO: khai báo Map tài khoản

    public AccountService() {
        // TODO: thêm 3 tài khoản
    }

    public String login(String username, String password) {
        // TODO
        return null;
    }
}
