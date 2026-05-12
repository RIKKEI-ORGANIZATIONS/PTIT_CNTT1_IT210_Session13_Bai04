Native Query (SQL thuần): Tương tác trực tiếp với các Bảng (Table) và Cột (Column) vật lý dưới Database.

HQL: Tương tác ở tầng ứng dụng, làm việc trực tiếp với Thực thể (Entity Class) và Thuộc tính (Property) trong mã nguồn Java.

Tại sao HQL giúp mã nguồn an toàn hơn khi Database thay đổi?

Tính đóng gói và dễ bảo trì (Maintainability): Giả sử một ngày đẹp trời, DBA quyết định đổi tên cột expiry_date thành expiration_dt trong Database. Nếu dùng SQL thuần, bạn phải vất vả tìm kiếm và sửa hàng loạt câu lệnh rải rác trong code. Với HQL, câu truy vấn chỉ quan tâm đến thuộc tính expiryDate của class Java. Bạn chỉ cần sửa duy nhất cấu hình @Column(name = "expiration_dt") trong file Entity Medicine.java. Toàn bộ code truy vấn HQL vẫn giữ nguyên không suy suyển!

Độc lập hệ quản trị CSDL (Database-Agnostic): HQL không phụ thuộc vào cú pháp riêng biệt của MySQL, PostgreSQL hay Oracle. Hibernate sẽ tự động làm "thông dịch viên" dịch câu HQL sang cú pháp SQL chuẩn xác tương ứng với Dialect bạn đã cấu hình ở Bài tập 1.

An toàn thời điểm biên dịch (Compile-time checking): Các IDE hiện tại hỗ trợ bắt lỗi HQL rất tốt. Nếu bạn gõ sai tên thuộc tính của Entity, nó sẽ báo đỏ ngay lúc gõ, thay vì chờ đến lúc ứng dụng chạy (Runtime) mới "nổ" lỗi như khi dùng chuỗi String SQL thuần.