# Automation Testing (Web & API) 2026 – VietIS Education

Repo mẫu và code bài giảng của khóa học.
**Mỗi học viên tạo một repo riêng** từ repo này để làm và nộp toàn bộ bài tập (Ex03–Ex07 và bài cuối khóa).

---

## 1. Chuẩn bị (tạo tài khoản ở nhà, các bước còn lại làm đầu buổi 3)

1. **Tạo tài khoản GitHub** tại https://github.com/signup và gửi **username** cho giảng viên qua nhóm lớp.
2. **Tạo repo của bạn từ repo mẫu**
   - Mở link repo mẫu giảng viên gửi → bấm nút xanh **Use this template** → **Create a new repository**.
   - **Include all branches**: tick (để có nhánh `develop`).
   - **Owner**: tài khoản của bạn.
   - **Repository name**: `vietis_automation_2026`.
   - Chọn **Private** → **Create repository**.
3. **Mời giảng viên vào repo**: repo của bạn → **Settings** → **Collaborators** → **Add people** → gõ `TheAnh11193`. Lời mời hết hạn sau 7 ngày.
4. **Clone về máy bằng SourceTree**
   - Trên repo của bạn: **Code** → **HTTPS** → copy link.
   - SourceTree → **Clone** → dán link → chọn thư mục không dấu, không khoảng trắng (ví dụ `D:\vietis\vietis_automation_2026`) → **Clone**.
   - Lần đầu đăng nhập GitHub qua trình duyệt. GitHub không nhận mật khẩu khi clone/push qua HTTPS; nếu bị hỏi Password thì dùng Personal Access Token.
   - Chuyển sang nhánh `develop`.
5. **Mở bằng IntelliJ IDEA**: **File → Open** → chọn thư mục vừa clone → **Open as Project**, đợi Maven tải thư viện xong.
6. **Kiểm tra môi trường**: mở `src/test/java/com/vietis/ex03/BasicExercisesTest.java` → chuột phải → **Run**. Thấy kết quả **đỏ** là môi trường đã chạy được (đỏ vì chưa làm bài).

---

## 2. Nộp mỗi bài tập

Mỗi bài làm trên **một nhánh riêng**, nộp bằng **Pull Request vào `develop`**. Không commit thẳng lên `develop` hay `main`.

1. SourceTree: chuyển về `develop` → **Pull**.
2. **Branch** → đặt tên theo mã bài: `Ex03`, `Ex04`… (bài cuối khóa: `CAP-01`, `CAP-02`…).
3. Làm bài đúng thư mục/package quy định (xem mục 3).
4. **Stage** → **Commit**, message có mã bài: `Ex03 Hoan thanh BasicExercises`.
5. **Push** nhánh lên GitHub.
6. Trên GitHub: **Compare & pull request**
   - **base: `develop`** ← compare: nhánh của bạn (kiểm tra kỹ, mặc định có thể là `main`).
   - Tiêu đề: `[Ex03] Nguyen Van A`.
   - Reviewers: `TheAnh11193` → **Create pull request**.
7. Sửa theo comment của giảng viên trên **cùng nhánh**, commit và push tiếp (PR tự cập nhật).
8. Bài đạt: giảng viên approve, bạn bấm **Merge pull request**.

---

## 3. Cấu trúc project

Toàn bộ code nằm trong `src/test`. Class có `main` đặt ở đây vẫn chạy bằng nút ▶ trong IntelliJ.

```
vietis_automation_2026/
├── pom.xml
├── docs/
│   ├── Ex01/            ← test case (Markdown)
│   ├── Ex07/            ← buổi 11–12: review code AI
│   └── CAP/             ← buổi 13–14: báo cáo bài cuối khóa
└── src/test/
    ├── java/com/vietis/
    │   ├── demo/b03 … b06, b09   ← code giảng viên gõ trên lớp
    │   ├── ex03/                 ← bài tập Java (buổi 3–4)
    │   ├── ex04/                 ← bài tập Selenium (buổi 5–6)
    │   └── framework/            ← từ buổi 7: pages, steps, utils, api…
    └── resources/                ← từ buổi 7: features, locators, serenity.conf…
```

Quy ước đặt tên class:

| Đuôi tên | Ví dụ | `mvn test` có chạy không |
|---|---|---|
| `...Demo` | `StringDemo`, `FirstSeleniumDemo` | Không – chạy tay bằng nút ▶ |
| `...Test` | `CartTest`, `LoginTest` | Có |

Ex03 – file nào làm gì:

| File | Học viên làm |
|---|---|
| `BasicExercises` (buổi 3) | Viết thân 5 method có `TODO` |
| `Product`, `Cart`, `AccountService` (buổi 4) | Khai báo field, viết thân method có `TODO` |
| `...Test` | **Không sửa** – chỉ bấm Run để kiểm tra |

---

## 4. Mục lục theo buổi

Nghỉ buổi nào thì xem dòng của buổi đó. Chọn **tag** `bNN` ở ô chọn nhánh để thấy project đúng như lúc kết thúc buổi.

| Buổi | Nội dung | Code demo | Bài tập | Hạn nộp | Tag |
|---|---|---|---|---|---|
| 1 | Tổng quan nghề, quy trình dự án | – | – | – | – |
| 2 | Kiểm thử hiệu năng (JMeter) | – | Ex02 | Theo GV Performance | – |
| 3 | Git cơ bản, cú pháp Java | `demo/b03` | Ex03 | Trước buổi 5 | `b03` |
| 4 | OOP, Collections, Exception | `demo/b04` | Ex03 | Trước buổi 5 | `b04` |
| 5 | Selenium cơ bản | `demo/b05` | Ex04 | Trước buổi 7 | `b05` |
| 6 | Locator, element khó, wait | `demo/b06` | Ex04 | Trước buổi 7 | `b06` |
| 7 | Framework Serenity + Cucumber | `framework` | Ex05 | Trước buổi 9 | `b07` |
| 8 | Scenario Outline, tag, report | `framework` | Ex05 | Trước buổi 9 | `b08` |
| 9 | API với Rest Assured | `demo/b09`, `framework/api` | Ex06 | Trước buổi 11 | `b09` |
| 10 | API (tiếp) | `framework/api` | Ex06 | Trước buổi 11 | `b10` |
| 11 | Report, flaky test, review PR | `framework` | Ex07 | Trước buổi 13 | `b11` |
| 12 | Chạy song song, mvn, CI/CD, AI | `framework` | Ex07 | Trước buổi 13 | `b12` |
| 13–14 | Bài cuối khóa | – | CAP | Theo sheet bài cuối khóa | `b13`, `b14` |
| 15 | Tổng kết | – | – | – | `b15` |

---

## 5. Lấy code bài giảng về repo của bạn

- Một vài file: mở file trên GitHub → nút **Copy raw file** → tạo file **cùng tên, cùng package** trong repo của bạn → dán.
- Nhiều file: **Code → Download ZIP** → giải nén → chép đúng thư mục vào project.
- Sau khi chép, kiểm tra dòng `package` đầu file khớp với thư mục.

---

## 6. Quy định

- Bài tập **tự làm, không dùng AI**.
- Không sửa file test giảng viên đưa sẵn (`...Test.java`).
- Không commit `target/`, `.idea/`, `*.iml` (đã có trong `.gitignore`).
- Vướng khi làm bài hoặc khi dùng Git: hỏi trong nhóm lớp, kèm ảnh chụp lỗi.
