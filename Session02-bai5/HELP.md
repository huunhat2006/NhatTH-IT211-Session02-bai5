Phần 1 - Phân tích logic
1. Thiết kế Endpoints & HTTP Methods
Để đại diện cho 3 loại điều ước khác nhau, 
 sử dụng các phương thức HTTP phù hợp với bản chất của hành động:
POST /api/v1/genie/wish-job: Ước có một công việc (Tạo mới tài nguyên - Job).
PUT /api/v1/genie/wish-power: Ước thay đổi năng lượng bản thân (Cập nhật trạng thái - Power).
GET /api/v1/genie/wish-wisdom: Ước nhận một lời khuyên thông thái (Lấy thông tin ngẫu nhiên).
GET /api/v1/genie/history: Xem lại lịch sử các điều ước.
2. Lựa chọn HTTP Status Codes
201 Created / 200 OK: Khi điều ước được thực hiện thành công.
403 Forbidden: Khi người dùng cố gắng ước điều ước thứ 4 (Hết lượt).
Đây là mã lỗi chuẩn để báo server hiểu yêu cầu nhưng từ chối thực hiện vì lý do nghiệp vụ.
400 Bad Request: Khi nội dung điều ước không hợp lệ (ví dụ: ước giàu sang quá mức cho phép).
404 Not Found: Nếu người dùng gọi sai endpoint của Thần Đèn.
3. Lưu trữ lịch sử
Vì đây là bài tập vận dụng, chúng ta sẽ sử dụng một List<String> 
trong bộ nhớ (In-memory) để lưu lại nhật ký.
dùng database (SQL/NoSQL) để dữ liệu không bị mất khi restart server.