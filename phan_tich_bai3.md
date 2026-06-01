# Bài Tập 3: Bảo Vệ Kho Hàng - Tích Hợp Spring Security Cơ Bản

## - Phân Tích Logic

### Câu hỏi: Tại sao khi truy cập '/products', bạn thấy danh sách sản phẩm mà không cần đăng nhập?

#### Nguyên nhân gốc rễ:

1. **Không có Spring Security dependency**
   - Project ban đầu không có thư viện `spring-boot-starter-security`
   - Khi không có Spring Security, ứng dụng Spring Boot chạy ở chế độ "mở hoàn toàn"
   - Mọi request HTTP đều được xử lý trực tiếp bởi Controller mà không qua bất kỳ lớp bảo mật nào

2. **Không có cơ chế xác thực (Authentication)**
   - Không có filter nào kiểm tra xem user đã đăng nhập hay chưa
   - Không có session management để lưu trạng thái đăng nhập
   - Không có cơ chế redirect đến trang login khi truy cập tài nguyên bảo vệ

3. **Không có phân quyền truy cập (Authorization)**
   - Không có cấu hình nào quy định endpoint nào cần bảo vệ
   - Tất cả các endpoint đều public (công khai)

4. **Luồng hoạt động khi chưa có Spring Security:**
   ```
   Client Request → DispatcherServlet → Controller → Response
   (Không có bước kiểm tra bảo mật nào)
   ```

5. **Luồng hoạt động sau khi tích hợp Spring Security:**
   ```
   Client Request → SecurityFilterChain → Kiểm tra xác thực 
   → Nếu chưa login → Redirect đến /login
   → Nếu đã login → Controller → Response
   ```

---