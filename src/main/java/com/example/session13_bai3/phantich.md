Khi Hibernate thấy Prescription tham chiếu tới các PrescriptionDetail chưa được lưu, nó không biết xử lý thế nào → ném lỗi

Hibernate sẽ:

Khi save(prescription)
→ tự động save() tất cả details
Khi delete(prescription)
→ tự động xóa toàn bộ details

Nếu dùng EAGER
Mỗi lần load Prescription → load toàn bộ details
Nếu có nhiều dòng thuốc → cực nặng
Dễ gây:
N+1 query problem
Memory overhead