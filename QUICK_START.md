# ⚡ Quick Start Guide

## 🎯 Mục Tiêu
Course Registration Application - Hệ thống đăng ký học phần cho sinh viên

---

## 🚀 3 Bước Chạy Ứng Dụng

### Step 1: Chạy Ứng Dụng
```bash
# Đóng Java cũ (nếu có)
taskkill /IM java.exe /F

# Chạy từ thư mục project
cd C:\Users\lebao\Downloads\LeBaoNgoc2092\LeBaoNgoc2092
java -jar target/LeBaoNgoc2092-0.0.1-SNAPSHOT.jar
```

### Step 2: Mở Browser
```
URL: http://localhost:8080/courses
```

### Step 3: Đăng Nhập Test
**Admin Account:**
- Username: `admin`
- Password: `admin123`

**Student Account:**
- Username: `student`
- Password: `student123`

---

## ✅ 8 Tính Năng - Tất Cả Hoàn Thành

| # | Tính Năng | Status | Điểm | URL |
|---|-----------|--------|------|-----|
| 1 | Home + Pagination | ✅ | 2.5 | `/courses` |
| 2 | Admin CRUD | ✅ | 1.5 | `/admin/courses` |
| 3 | Đăng Ký | ✅ | 1.0 | `/register` |
| 4 | Security Config | ✅ | 0.5 | - |
| 5 | Login | ✅ | 0.5 | `/login` |
| 6 | Enroll Course | ✅ | 1.0 | Click "Đăng ký" |
| 7 | My Courses | ✅ | 1.0 | `/enroll/my` |
| 8 | Search | ✅ | 0.5 | Header search box |
| **TOTAL** | | ✅ | **8.0** | |

---

## 📋 Hướng Dẫn Sử Dụng

### 👤 Sinh Viên (Student)
```
1. Vào http://localhost:8080/courses
2. Xem danh sách học phần
3. Đăng ký bằng tài khoản: student / student123
4. Click nút "Đăng ký" trên học phần
5. Xem "My Enrollments" để kiểm tra
```

### 👨‍💼 Quản Trị Viên (Admin)
```
1. Vào http://localhost:8080/login
2. Đăng nhập: admin / admin123
3. Click "Admin - Courses" trong navbar
4. Tạo/Sửa/Xóa học phần
```

### 🔍 Tìm Kiếm
```
1. Trên trang home, có thanh search ở navbar
2. Nhập tên khóa học (VD: "Java")
3. Kết quả sẽ hiển thị ngay
```

---

## 📂 Tài Liệu Chi Tiết

| File | Nội Dung |
|------|---------|
| [README_COMPLETE.md](README_COMPLETE.md) | 📚 Tài liệu đầy đủ |
| [IMPLEMENTATION_SUMMARY.md](IMPLEMENTATION_SUMMARY.md) | 🔧 Chi tiết triển khai |
| [TESTING_GUIDE.md](TESTING_GUIDE.md) | 🧪 Hướng dẫn kiểm tra |

---

## 🐛 Sự Cố Thường Gặp

### ❌ Lỗi: Port 8080 đang sử dụng
```bash
taskkill /IM java.exe /F
```

### ❌ Lỗi: Không kết nối được MySQL
```bash
# Kiểm tra MySQL chạy
tasklist | findstr mysqld

# Nếu chưa chạy, khởi động MySQL
```

### ❌ Lỗi: Database không tồn tại
```bash
# Tạo database
mysql -u root -e "CREATE DATABASE studentdb CHARACTER SET utf8mb4;"
```

---

## 🧪 Kiểm Tra Nhanh

### Test 1: Home Page
```
✅ Mở http://localhost:8080/courses
✅ Thấy 5 học phần trên 1 trang
✅ Cmd Next → Trang tiếp theo
```

### Test 2: Search
```
✅ Gõ "Java" → Enter
✅ Thấy kết quả chứa "Java"
```

### Test 3: Đăng Ký & Đăng Nhập
```
✅ Click "Đăng ký" → Tạo tài khoản
✅ Đăng nhập → Xem trang home
```

### Test 4: Enroll
```
✅ Đăng nhập là student
✅ Click "Đăng ký" trên course
✅ Vào "My Enrollments" xem
```

### Test 5: Admin Panel
```
✅ Đăng nhập là admin
✅ Click "Admin - Courses"
✅ Tạo/Sửa/Xóa khóa học
```

---

## 📊 Database

```
Tự động tạo 6 bảng:
- Student: Sinh viên
- Role: Admin, Student
- student_role: Liên kết
- Course: Khóa học
- Category: Danh mục
- Enrollment: Đăng ký
```

**Dữ liệu mẫu:**
- Admin: admin / admin123
- Student: student / student123
- 3 Khóa học mẫu

---

## ✨ Điểm Nổi Bật

✅ Full Spring Boot Application
✅ Spring Security (Role-based)
✅ MySQL Database
✅ Thymeleaf Template
✅ Responsive UI
✅ Pagination
✅ Search Function
✅ CRUD Operations
✅ Password Encryption

---

## 📞 Liên Hệ

Nếu có lỗi, kiểm tra:
1. MySQL đang chạy?
2. Port 8080 free?
3. Java 21 installed?

**Logs:** Xem terminal output khi chạy ứng dụng

---

**Status: ✅ READY TO SUBMIT**

Tất cả 8 yêu cầu đã hoàn thành! 🎉
