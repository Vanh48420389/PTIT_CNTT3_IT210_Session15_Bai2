Phần 1 - Phân tích logic
Lý do câu lệnh UPDATE không tác động được vào CSDL dù không báo lỗi biên dịch là vì:

Mặc định của @Query: Trong Spring Data JPA, annotation @Query được thiết kế mặc định để thực thi các câu lệnh DQL (Data Query Language), tức là chỉ dùng để SELECT (đọc dữ liệu).

Thiếu cờ báo hiệu thay đổi dữ liệu: Khi bạn viết một câu lệnh UPDATE hoặc DELETE (thuộc nhóm DML - Data Manipulation Language), Spring Data JPA không tự động hiểu đây là một thao tác làm thay đổi cơ sở dữ liệu. Nó vẫn cố gắng thực thi như một câu lệnh SELECT, dẫn đến việc không có dữ liệu nào được cập nhật. Nếu ở tầng Service hoặc Controller có dùng try-catch nuốt lỗi, hệ thống sẽ im lặng cho qua và báo "thành công" ảo.

Thiếu Transaction: Các thao tác thay đổi dữ liệu (Update/Delete) trong JPA bắt buộc phải nằm trong một Transaction (giao dịch) để đảm bảo tính toàn vẹn dữ liệu (Rollback nếu có lỗi).