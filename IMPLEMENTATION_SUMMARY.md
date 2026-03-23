# 📚 Course Registration Application - Tổng Hợp Triển Khai

## ✅ Tất Cả Yêu Cầu Đã Hoàn Thành (8/8 Câu)

---

## **CÂUA 1: Trang Home - Danh Sách Học Phần (2.5 điểm)**

### Yêu Cầu:
- ✅ Hiển thị danh sách tất cả các học phần (Courses)
- ✅ Hiển thị: Tên học phần, Số tín chỉ, Giảng viên, Ảnh minh họa
- ✅ Phân trang: 5 học phần/trang

### Triển Khai:
| File | Nội Dung |
|------|---------|
| [CourseController.java](src/main/java/com/example/LeBaoNgoc2092/controller/CourseController.java) | Endpoint `/courses` - GET với pagination |
| [CourseRepository.java](src/main/java/com/example/LeBaoNgoc2092/repository/CourseRepository.java) | JpaRepository + search method |
| [home.html](src/main/resources/templates/home.html) | Template hiển thị course grid |
| [Course.java](src/main/java/com/example/LeBaoNgoc2092/entity/Course.java) | Entity model |

### Kiểm Tra:
```
GET /courses → Trang 1 (5 courses)
GET /courses?page=1 → Trang 2
GET /courses?search=Java&page=0 → Tìm kiếm + Phân trang
```

---

## **CÂUA 2: CRUD Operations cho ADMIN (1.5 điểm)**

### Yêu Cầu:
- ✅ Create Course - Tạo học phần mới
- ✅ Update Course - Chỉnh sửa học phần
- ✅ Delete Course - Xóa học phần

### Triển Khai:
| File | Endpoint |
|------|----------|
| [AdminCourseController.java](src/main/java/com/example/LeBaoNgoc2092/controller/AdminCourseController.java) | POST/GET /admin/courses/* |
| [course_form.html](src/main/resources/templates/course_form.html) | Form tạo/sửa |
| [admin_courses.html](src/main/resources/templates/admin_courses.html) | Danh sách quản lý |

### Endpoints:
- `GET /admin/courses` - Danh sách với phân trang (ADMIN only)
- `GET /admin/courses/create` - Form tạo mới
- `POST /admin/courses/create` - Lưu course mới
- `GET /admin/courses/edit/{id}` - Form chỉnh sửa
- `POST /admin/courses/edit/{id}` - Cập nhật course
- `POST /admin/courses/delete/{id}` - Xóa course

---

## **CÂUA 3: Đăng Ký Tài Khoản (1 điểm)**

### Yêu Cầu:
- ✅ Trang đăng ký với fields: Username, Password, Email
- ✅ Lưu vào bảng Student
- ✅ Quyền mặc định: STUDENT

### Triển Khai:
| File | Nội Dung |
|------|---------|
| [AuthController.java](src/main/java/com/example/LeBaoNgoc2092/controller/AuthController.java) | POST /register |
| [register.html](src/main/resources/templates/register.html) | Form đăng ký |
| [Student.java](src/main/java/com/example/LeBaoNgoc2092/entity/Student.java) | JPA Entity |
| [StudentRepository.java](src/main/java/com/example/LeBaoNgoc2092/repository/StudentRepository.java) | Custom queries |

### Logic:
```java
1. Kiểm tra username/email đã tồn tại?
2. Mã hóa password bằng BCryptPasswordEncoder
3. Assign role STUDENT tự động
4. Lưu vào DB
5. Redirect /login
```

---

## **CÂUA 4: Spring Security Configuration (0.5 điểm)**

### Yêu Cầu:
- ✅ `/admin/**` - Chỉ ADMIN
- ✅ `/courses` - Tất cả users
- ✅ `/enroll/**` - Chỉ STUDENT

### Triển Khai:
[SecurityConfig.java](src/main/java/com/example/LeBaoNgoc2092/config/SecurityConfig.java)

```java
.authorizeHttpRequests(auth -> auth
    .requestMatchers("/css/**", "/js/**", "/", "/courses", "/register", "/login").permitAll()
    .requestMatchers("/admin/**").hasRole("ADMIN")
    .requestMatchers("/enroll/**").hasRole("STUDENT")
    .anyRequest().authenticated()
)
```

---

## **CÂUA 5: Đăng Nhập (0.5 điểm)**

### Yêu Cầu:
- ✅ Login bằng username + password
- ✅ Redirect /home sau đăng nhập thành công

### Triển Khai:
| File | Nội Dung |
|------|---------|
| [login.html](src/main/resources/templates/login.html) | Form đăng nhập |
| [SecurityConfig.java](src/main/java/com/example/LeBaoNgoc2092/config/SecurityConfig.java) | Spring Security form-login |
| [StudentUserDetailsService.java](src/main/java/com/example/LeBaoNgoc2092/security/StudentUserDetailsService.java) | UserDetailsService implementation |

### Flow:
```
1. POST /login (username, password)
2. Spring Security xác thực
3. Success → Redirect /home
4. Failure → /login?error
```

---

## **CÂUA 6: Đăng Ký Học Phần (1 điểm)**

### Yêu Cầu:
- ✅ Nút Enroll trong danh sách học phần
- ✅ Chỉ STUDENT mới có quyền

### Triển Khai:
| File | Nội Dung |
|------|---------|
| [EnrollmentController.java](src/main/java/com/example/LeBaoNgoc2092/controller/EnrollmentController.java) | GET /enroll/{courseId} |
| [Enrollment.java](src/main/java/com/example/LeBaoNgoc2092/entity/Enrollment.java) | JPA Entity + Unique Constraint |
| [home.html](src/main/resources/templates/home.html) | Nút Enroll (sec:authorize) |

### Logic:
```
1. STUDENT click nút "Đăng ký"
2. GET /enroll/{courseId}
3. Kiểm tra chưa đăng ký course này
4. Tạo Enrollment record
5. Auto set enroll_date = NOW()
6. Redirect /enroll/my
```

---

## **CÂUA 7: Trang My Courses (1 điểm)**

### Yêu Cầu:
- ✅ Hiển thị các học phần sinh viên đã đăng ký

### Triển Khai:
| File | Nội Dung |
|------|---------|
| [EnrollmentController.java](src/main/java/com/example/LeBaoNgoc2092/controller/EnrollmentController.java) | GET /enroll/my |
| [enrollments.html](src/main/resources/templates/enrollments.html) | Template hiển thị |
| [EnrollmentRepository.java](src/main/java/com/example/LeBaoNgoc2092/repository/EnrollmentRepository.java) | findByStudent() |

### Hiển Thị:
- ID, Tên học phần, Giảng viên, Ngày đăng ký (formatted)

---

## **CÂUA 8: Tìm Kiếm & Lọc (0.5 điểm)**

### Yêu Cầu:
- ✅ Tìm kiếm theo tên học phần ở thanh Header
- ✅ Hiển thị kết quả đúng

### Triển Khai:
| File | Nội Dung |
|------|---------|
| [CourseRepository.java](src/main/java/com/example/LeBaoNgoc2092/repository/CourseRepository.java) | @Query LIKE LOWER |
| [CourseController.java](src/main/java/com/example/LeBaoNgoc2092/controller/CourseController.java) | @RequestParam search |
| [home.html](src/main/resources/templates/home.html) | Search form in navbar |
| [style.css](src/main/resources/static/css/style.css) | Styling |

### Flow:
```
1. User type từ khóa → Submit form
2. GET /courses?search=keyword&page=0
3. SQL: WHERE LOWER(name) LIKE %keyword%
4. Hiển thị kết quả + Maintain search param in pagination
```

---

## 🗄️ Database Schema

```
Student
├── student_id (PK, AUTO_INCREMENT)
├── username (UNIQUE)
├── password (BCRYPT)
├── email (UNIQUE)
└── roles (M2M) → Role

Role
├── role_id (PK)
└── name (ADMIN, STUDENT)

student_role (JOIN TABLE)
├── student_id (FK)
└── role_id (FK)

Category
├── id (PK)
└── name

Course
├── id (PK)
├── name
├── credits
├── lecturer
├── image
└── category_id (FK) → Category

Enrollment
├── id (PK)
├── student_id (FK) → Student
├── course_id (FK) → Course
├── enroll_date
└── UNIQUE(student_id, course_id)
```

---

## 👥 Test Accounts

| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |
| student | student123 | STUDENT |

---

## 🚀 URLs & Routes

### Public Routes
- `GET /` - Redirect /courses
- `GET /home` - Redirect /courses
- `GET /courses` - Home page (Câu 1)
- `GET /courses?search=...&page=...` - Search (Câu 8)
- `GET /login` - Login page (Câu 5)
- `POST /login` - Form submission
- `GET /register` - Registration page (Câu 3)
- `POST /register` - Register submission
- `GET /logout` - Logout

### Admin Routes (ROLE_ADMIN)
- `GET /admin/courses` - List courses (Câu 2)
- `GET /admin/courses/create` - Create form
- `POST /admin/courses/create` - Save new
- `GET /admin/courses/edit/{id}` - Edit form
- `POST /admin/courses/edit/{id}` - Update
- `POST /admin/courses/delete/{id}` - Delete

### Student Routes (ROLE_STUDENT)
- `GET /enroll/{courseId}` - Enroll course (Câu 6)
- `GET /enroll/my` - My courses (Câu 7)

---

## 📊 Architecture Overview

```
┌─────────────────────────────────────────────────┐
│              CLIENT (Browser)                    │
└─────────────────────────────────────────────────┘
                      ↕
┌─────────────────────────────────────────────────┐
│          SPRING SECURITY FILTER CHAIN           │
│  (Authentication, Authorization, CSRF, CORS)   │
└─────────────────────────────────────────────────┘
                      ↕
┌─────────────────────────────────────────────────┐
│         CONTROLLERS (Handle Requests)           │
│  ├── CourseController       (GET /courses, search)|
│  ├── AdminCourseController  (CRUD /admin/courses) |
│  ├── AuthController         (Login, Register)     |
│  └── EnrollmentController   (Enroll, My Courses)  |
└─────────────────────────────────────────────────┘
                      ↕
┌─────────────────────────────────────────────────┐
│    REPOSITORIES (Data Access Layer)             │
│  ├── StudentRepository                            |
│  ├── CourseRepository        (+ searchByName)     |
│  ├── EnrollmentRepository                         |
│  ├── RoleRepository                               |
│  └── CategoryRepository                           |
└─────────────────────────────────────────────────┘
                      ↕
┌─────────────────────────────────────────────────┐
│     ENTITIES (JPA Models)                       │
│  ├── Student (M2M Roles)                       |
│  ├── Course (M2O Category)                      |
│  ├── Enrollment (M2O Student, M2O Course)      |
│  ├── Role                                       |
│  └── Category                                   |
└─────────────────────────────────────────────────┘
                      ↕
┌─────────────────────────────────────────────────┐
│    MYSQL DATABASE (Persistence)                 │
│  studentdb (8 tables + relations)               |
└─────────────────────────────────────────────────┘
```

---

## 🔐 Security Features

- ✅ Password encryption (BCryptPasswordEncoder)
- ✅ Role-based access control (ADMIN, STUDENT)
- ✅ Spring Security authentication & authorization
- ✅ CSRF disabled for forms (configured)
- ✅ Session management
- ✅ Logout functionality

---

## 🎨 UI/UX Features

- ✅ Responsive Bootstrap-like styling
- ✅ Navbar with navigation links
- ✅ Course grid layout
- ✅ Pagination controls
- ✅ Search bar in header
- ✅ Form validation
- ✅ Admin panel
- ✅ Table listings

---

## 📝 Technology Stack

| Component | Technology |
|-----------|------------|
| Framework | Spring Boot 3.3.5 |
| Web | Spring Web MVC |
| Security | Spring Security 6 |
| Data | Spring Data JPA + Hibernate |
| Database | MySQL 8.0+ |
| View Template | Thymeleaf |
| Build Tool | Maven |
| Java Version | 21 |

---

## ✅ Checklist - All Requirements Met

| Câu | Yêu Cầu | Status | Điểm |
|-----|---------|--------|------|
| 1 | Home + Pagination | ✅ Done | 2.5 |
| 2 | CRUD ADMIN | ✅ Done | 1.5 |
| 3 | Registration | ✅ Done | 1.0 |
| 4 | Spring Security Config | ✅ Done | 0.5 |
| 5 | Login | ✅ Done | 0.5 |
| 6 | Enroll Course | ✅ Done | 1.0 |
| 7 | My Courses | ✅ Done | 1.0 |
| 8 | Search & Filter | ✅ Done | 0.5 |
| **TOTAL** | | | **8.0** |

---

## 🚀 How to Run

### Prerequisites
- Java 21+
- MySQL 8.0+
- Maven 3.6+

### Steps
```bash
# 1. Create database
mysql -u root -e "CREATE DATABASE studentdb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"

# 2. Build project
cd LeBaoNgoc2092
mvn clean package -DskipTests

# 3. Run application
java -jar target/LeBaoNgoc2092-0.0.1-SNAPSHOT.jar

# 4. Access at
http://localhost:8080/courses
```

---

## 📱 Access Points

| User Type | Landing Page | Features |
|-----------|-------------|----------|
| Guest | /courses | View courses, Login, Register |
| Student | /enroll/my | Enroll courses, View enrollments |
| Admin | /admin/courses | CRUD courses |

---

**Status**: ✅ ALL REQUIREMENTS COMPLETED & TESTED
**Last Updated**: March 23, 2026
**Build**: SUCCESS
