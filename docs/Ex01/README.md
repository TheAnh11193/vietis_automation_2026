# Ex03 – Lập trình Java cơ bản

| Phần | Giao | Hạn nộp | File làm bài |
|---|---|---|---|
| **Phần 1** – Biến, if/else, vòng lặp, String | **Cuối buổi 3** | Trước buổi 4 | `ex03/BasicExercises.java` |
| **Phần 2** – Class, List/Map, Exception | **Cuối buổi 4** | Trước buổi 5 | `ex03/Product.java`, `ex03/Cart.java`, `ex03/AccountService.java` |

## Chuẩn bị
- Đã tạo repo của bạn bằng **Use this template**, clone về máy và mở bằng IntelliJ (README gốc, mục 1).
- Tất cả file của Ex03 **đã có sẵn** trong `src/test/java/com/vietis/ex03/`. Không cần copy thêm file nào.
- Kiểm tra: chuột phải `BasicExercisesTest` → **Run**. Thấy **đỏ** là đúng (vì chưa làm bài).

## Quy tắc chung
- Chỉ viết code ở chỗ có `// TODO`. Xóa dòng `return null;` / `return 0;` / `return false;` tạm thời khi đã viết code thật.
- **Không đổi** tên method, tham số, kiểu trả về. File test gọi đúng tên đó, đổi là test báo lỗi đỏ ngay.
- **Không sửa** các file `...Test.java`. Đây là "người chấm bài".
- Đọc kỹ chú thích `/** ... */` phía trên mỗi method: đề bài và ví dụ nằm ở đó.

## Phần 1 – làm gì
File: `BasicExercises.java`. Viết thân 5 method:

| Bài | Method | Nội dung | Kiến thức dùng | Tham khảo |
|---|---|---|---|---|
| 1 | `calcAmount` | Thành tiền = giá × số lượng | Phép tính, kiểu `double` / `int` | `demo/b03/VariablesDemo`, `PriceCalculator` |
| 2 | `grade` | Xếp loại theo điểm, điểm ngoài 0–10 là "Không hợp lệ" | `if / else if / else` | `demo/b03/ControlFlowDemo` |
| 3a | `sum` | Tổng các giá trong mảng | Vòng lặp `for` | `demo/b03/ControlFlowDemo` |
| 3b | `max` | Giá lớn nhất trong mảng | Vòng lặp + so sánh | `demo/b03/ControlFlowDemo` |
| 4 | `isValidEmail` | Kiểm tra email theo 4 điều kiện trong chú thích | `null`, `isEmpty()`, `indexOf()` | `demo/b03/StringDemo` |

Gợi ý:
- Bài 2: kiểm tra trường hợp **không hợp lệ trước**, rồi xét từ điểm cao xuống thấp.
- Bài 3b: lấy phần tử đầu tiên làm "lớn nhất tạm", đi qua các phần tử còn lại để so sánh.
- Bài 4: kiểm tra `null` **trước** khi gọi bất kỳ method nào của chuỗi. `indexOf("@")` trả về vị trí của `@` (không có thì trả về `-1`). `indexOf(".", viTri)` tìm dấu chấm bắt đầu từ vị trí `viTri`.

Kiểm tra: chuột phải `BasicExercisesTest` → **Run**. **4/4 test xanh** là xong phần 1.

## Phần 2 – làm gì
Làm **theo thứ tự** Product → Cart → AccountService (Cart dùng Product).

| Bài | File | Nội dung | Kiến thức dùng | Tham khảo |
|---|---|---|---|---|
| 1 | `Product` | 2 field private `name`, `price`; constructor, getter, `setPrice` (giá âm thì ném lỗi), `toString` | Class, encapsulation, `throw` | `demo/b04/OopDemo`, `demo/b04/Product` |
| 2 | `Cart` | Danh sách `ArrayList<Product>`; thêm, đếm, tổng tiền, sản phẩm đắt nhất (giỏ rỗng thì ném lỗi) | `List`, vòng lặp, Exception | `demo/b04/CollectionsDemo`, `ExceptionDemo` |
| 3 | `AccountService` | `HashMap` username → password; `login` trả về đúng thông báo như saucedemo | `Map`, `if / else`, so sánh chuỗi | `demo/b04/CollectionsDemo` |

Gợi ý:
- So sánh chuỗi dùng `.equals(...)`, **không** dùng `==`.
- Thiếu `import` (đỏ chữ `ArrayList`, `HashMap`): đặt con trỏ vào chữ đỏ, nhấn **Alt + Enter** → Import class.
- `Cart.total()`: làm tròn 2 chữ số bằng `Math.round(tong * 100) / 100.0`.
- `toString()` của Product: giá in đúng 2 chữ số thập phân, ví dụ dùng `String.format("%s - $%.2f", name, price)`.
- `AccountService.login`: xét điều kiện **theo đúng thứ tự** trong bảng ở chú thích (trống username → trống password → sai → bị khóa → OK). Dùng `accounts.containsKey(...)` và `accounts.get(...)`.

Kiểm tra: chuột phải `CartTest` và `AccountServiceTest` → **Run**. **9/9 test xanh** là xong phần 2.

## Chạy cả bài
Chuột phải thư mục (package) `ex03` → **Run 'Tests in ex03'**. **13/13 test xanh** là hoàn thành Ex03.

## Lỗi hay gặp
| Hiện tượng | Nguyên nhân thường gặp |
|---|---|
| `expected: <59.98> but was: <0.0>` | Chưa xóa dòng `return 0;` tạm thời, hoặc chưa viết code |
| `NullPointerException` | Bài 4: gọi method trên chuỗi `null`. Phần 2: quên khởi tạo `new ArrayList<>()` / `new HashMap<>()` |
| `cannot find symbol` | Gõ sai tên biến/method, hoặc thiếu `import` |
| Test "Khá" với 6.5 bị đỏ | Dùng `>` thay vì `>=` |
| Login luôn ra "Username and password do not match" | So sánh chuỗi bằng `==` thay vì `.equals()` |

## Nộp bài
Cả 2 phần nộp chung **một nhánh `Ex03`**, **một Pull Request**:
1. SourceTree: về `main` → **Pull** → tạo nhánh `Ex03`.
2. **Phần 1**: làm xong → commit `Ex03 Phan 1 BasicExercises` → push → tạo Pull Request vào `main`, tiêu đề `[Ex03] Họ Tên`, reviewer `TheAnh11193`. Hạn: **trước buổi 4**.
3. **Phần 2**: làm tiếp **trên cùng nhánh `Ex03`** → commit `Ex03 Phan 2 Product Cart AccountService` → push. Pull Request cũ tự cập nhật, **không tạo PR mới**. Hạn: **trước buổi 5**.
4. Sửa theo comment của giảng viên trên cùng nhánh. Giảng viên approve thì bấm **Merge pull request**.

## Tiêu chí chấm (cả bài – 10 điểm)
| Tiêu chí | Điểm |
|---|---|
| Phần 1: 4 test `BasicExercisesTest` chạy xanh | 4 |
| Phần 2: 9 test `CartTest` + `AccountServiceTest` chạy xanh | 4 |
| Không sửa file test, không đổi tên method; field để `private` | 1 |
| Commit có mã bài, nộp đúng hạn từng phần, không commit `target/`, `.idea/` | 1 |
