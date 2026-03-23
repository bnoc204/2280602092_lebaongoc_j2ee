# 🧪 Testing Guide - Course Registration Application

## 📋 Pre-Testing Setup

### 1. Ensure Application is Running
```bash
# Kill any Java processes on port 8080
taskkill /IM java.exe /F

# Start the application
cd C:\Users\lebao\Downloads\LeBaoNgoc2092\LeBaoNgoc2092
java -jar target/LeBaoNgoc2092-0.0.1-SNAPSHOT.jar
```

### 2. Access Application
```
URL: http://localhost:8080/courses
```

### 3. Test Accounts
| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |
| student | student123 | STUDENT |

---

## 📝 Testing Checklist

### ✅ **CÂUA 1: Home Page & Pagination (2.5 points)**

#### Test 1.1: Display Course List
- [ ] Navigate to `http://localhost:8080/courses`
- [ ] Verify page displays courses with:
  - [ ] Course name visible
  - [ ] Number of credits
  - [ ] Lecturer name
  - [ ] Course image (thumbnail)
- [ ] At least 3 courses should be visible

#### Test 1.2: Pagination (5 courses per page)
- [ ] Count courses on page → Should be exactly 5 (or less if fewer total)
- [ ] Click "Next" button → Navigate to page 2
- [ ] Verify URL changes: `/courses?page=1`
- [ ] Click "Previous" → Back to page 1
- [ ] Verify URL: `/courses?page=0`
- [ ] Current page indicator shows correct number

---

### ✅ **CÂUA 2: Admin CRUD Operations (1.5 points)**

#### Prerequisites: Login as Admin
1. Logout if logged in
2. Navigate to `/login`
3. Enter: `admin` / `admin123`
4. Click Login
5. Should redirect to home page

#### Test 2.1: Create Course
- [ ] Click "Admin - Courses" in navbar
- [ ] URL should be `/admin/courses`
- [ ] Click "Tạo học phần mới" button
- [ ] Form appears with fields:
  - [ ] Tên (Name)
  - [ ] Tín chỉ (Credits - number)
  - [ ] Giảng viên (Lecturer)
  - [ ] Ảnh URL (Image URL)
- [ ] Fill form with test data:
  ```
  Tên: Test Course
  Tín chỉ: 3
  Giảng viên: Test Lecturer
  Ảnh URL: https://via.placeholder.com/120
  ```
- [ ] Click "Lưu"
- [ ] Redirects back to admin courses list
- [ ] New course appears in the table

#### Test 2.2: Update Course
- [ ] In admin courses table, find a course
- [ ] Click "Edit" button
- [ ] Form pre-fills with current data
- [ ] Change one field (e.g., name to "Updated Test")
- [ ] Click "Lưu"
- [ ] Verify course is updated in the list

#### Test 2.3: Delete Course
- [ ] In admin courses table, find the test course
- [ ] Click "Delete" button
- [ ] Confirmation dialog appears
- [ ] Click "OK" to confirm
- [ ] Course disappears from list

#### Test 2.4: Admin Pagination
- [ ] Check pagination in admin courses page
- [ ] Should show 5 courses per page
- [ ] Test "Previous" and "Next" buttons

---

### ✅ **CÂUA 3: Student Registration (1.0 points)**

#### Test 3.1: Register New Student
- [ ] Logout (click Logout in navbar)
- [ ] Navigate to `/register`
- [ ] See registration form with fields:
  - [ ] Username
  - [ ] Email
  - [ ] Password
- [ ] Fill with new test data:
  ```
  Username: teststudent
  Email: test@example.com
  Password: test123456
  ```
- [ ] Click "Đăng ký" button
- [ ] Page redirects to login with message "Đăng ký thành công"

#### Test 3.2: Login with New Account
- [ ] Enter new credentials
- [ ] Should successfully login
- [ ] Redirects to home page
- [ ] Navbar should show logout option (not login)

#### Test 3.3: Verify Default STUDENT Role
- [ ] After registration, try accessing `/admin/courses`
- [ ] Should get access denied or redirect to login
- [ ] Regular student role is confirmed

#### Test 3.4: Validation
- [ ] Try register with existing username
- [ ] Should show error message
- [ ] Try register with existing email
- [ ] Should show error message

---

### ✅ **CÂUA 4: Spring Security Configuration (0.5 points)**

#### Test 4.1: Public Routes (No Login Required)
- [ ] Logout
- [ ] Access `/courses` → ✅ Should work
- [ ] Access `/register` → ✅ Should work
- [ ] Access `/login` → ✅ Should work

#### Test 4.2: Admin Routes (Only ADMIN)
- [ ] Logout
- [ ] Try access `/admin/courses` → ❌ Redirects to login
- [ ] Login as admin → ✅ Access granted
- [ ] Logout
- [ ] Login as student → ❌ Redirects to login when accessing `/admin/courses`

#### Test 4.3: Student Routes (Only STUDENT)
- [ ] Logout
- [ ] Try access `/enroll/1` → ❌ Redirects to login
- [ ] Login as student → ✅ Access granted or shows courses
- [ ] Login as admin → ❌ Redirects to login or error

---

### ✅ **CÂUA 5: Login Functionality (0.5 points)**

#### Test 5.1: Successful Login
- [ ] Navigate to `/login`
- [ ] Enter: `admin` / `admin123`
- [ ] Click "Login"
- [ ] **VERIFY**: Redirects to `/courses` (or home)
- [ ] Navbar shows logout option

#### Test 5.2: Failed Login
- [ ] Navigate to `/login`
- [ ] Enter: `admin` / `wrongpassword`
- [ ] Click "Login"
- [ ] See error message
- [ ] Stays on login page

#### Test 5.3: Session Persistence
- [ ] Login as admin
- [ ] Refresh page → Still logged in
- [ ] Navigate to different page → Still logged in
- [ ] Click Logout → Back to login page

---

### ✅ **CÂUA 6: Enroll Course (1.0 points)**

#### Prerequisites: Login as Student
1. Logout if needed
2. Navigate to `/login`
3. Enter: `student` / `student123`
4. Click Login

#### Test 6.1: Enroll Button Visibility
- [ ] On home page (`/courses`)
- [ ] Should see "Đăng ký" button on each course card
- [ ] **IMPORTANT**: Button should only visible to STUDENT role

#### Test 6.2: Verify Non-Student Cannot Enroll
- [ ] Logout
- [ ] See home page anonymously
- [ ] **Verify**: "Đăng ký" button should NOT be visible to anonymous users

#### Test 6.3: Enroll into Course
- [ ] Logged in as student
- [ ] Click "Đăng ký" button on a course
- [ ] Should redirect to `/enroll/my`
- [ ] Newly enrolled course appears in the my courses list

#### Test 6.4: Prevent Duplicate Enrollment
- [ ] Try to enroll the same course again (if possible from list)
- [ ] Should prevent duplicate or show it's already enrolled

---

### ✅ **CÂUA 7: My Courses Page (1.0 points)**

#### Prerequisites: Logged in as Student with Enrollments
1. Ensure student is logged in
2. Student should have enrolled in at least 1 course

#### Test 7.1: View My Courses
- [ ] Click "My Enrollments" in navbar
- [ ] URL should be `/enroll/my`
- [ ] Page displays a table with columns:
  - [ ] ID
  - [ ] Course name
  - [ ] Lecturer
  - [ ] Enrollment date/time

#### Test 7.2: Display Correct Data
- [ ] Verify each row shows:
  - [ ] Correct course name
  - [ ] Correct lecturer name
  - [ ] Enrollment date in format: YYYY-MM-DD HH:MM
- [ ] Only show courses enrolled by current student

#### Test 7.3: Navbar Link
- [ ] "My Enrollments" link visible in navbar when logged in
- [ ] "My Enrollments" link NOT visible when not logged in

---

### ✅ **CÂUA 8: Search & Filter (0.5 points)**

#### Test 8.1: Search Bar Location
- [ ] On home page
- [ ] Search input visible in navbar
- [ ] Search button/submit visible

#### Test 8.2: Search by Course Name
- [ ] Login (or stay anonymous - search should work for all)
- [ ] Type "Java" in search box
- [ ] Click search button
- [ ] URL changes: `/courses?search=Java&page=0`
- [ ] Results show only courses containing "Java" in name
- [ ] Page header shows "Kết quả tìm kiếm: Java"

#### Test 8.3: Case-Insensitive Search
- [ ] Try search "JAVA" (uppercase)
- [ ] Should still find "Java Spring Boot" (case-insensitive)
- [ ] Try search "java" (lowercase)
- [ ] Should work the same

#### Test 8.4: Pagination with Search
- [ ] Perform search for common keyword
- [ ] If results > 5, pagination should work
- [ ] Click next page
- [ ] URL: `/courses?search=keyword&page=1`
- [ ] Search keyword maintained in pagination

#### Test 8.5: Clear Search
- [ ] Type a search
- [ ] Click search
- [ ] Clear search box
- [ ] Click search again (empty)
- [ ] Should show all courses again

---

## 🐛 Common Issues & Solutions

### Issue: Whitelabel Error Page
**Solution:**
- Check URL is correct
- Verify you're accessing public routes or logged in with correct role
- Check browser Console (F12) for specific error

### Issue: Port 8080 Already in Use
**Solution:**
```bash
taskkill /IM java.exe /F
```

### Issue: Database Connection Failed
**Solution:**
1. Check MySQL is running: `tasklist | findstr mysqld`
2. Verify `application.properties` has correct credentials
3. Stop and restart MySQL if needed

### Issue: Page Styling Looks Broken
**Solution:**
- Clear browser cache: Ctrl+Shift+Delete
- Or use Ctrl+F5 to force refresh

---

## ✅ Final Verification Checklist

- [ ] Application starts without errors
- [ ] Home page displays courses
- [ ] Pagination works (5 courses/page)
- [ ] Admin can create courses
- [ ] Admin can edit courses
- [ ] Admin can delete courses
- [ ] User can register new account
- [ ] User can login
- [ ] Student can enroll courses
- [ ] Student can view enrolled courses
- [ ] Search works (case-insensitive)
- [ ] Search maintains pagination
- [ ] Student role restricted from admin routes
- [ ] Admin role can access admin routes
- [ ] Security configuration working

---

## 📊 Expected Test Results Summary

| Feature | Status | Points |
|---------|--------|--------|
| Home + Pagination | ✅ | 2.5 |
| Admin CRUD | ✅ | 1.5 |
| Registration | ✅ | 1.0 |
| Security Config | ✅ | 0.5 |
| Login | ✅ | 0.5 |
| Enroll | ✅ | 1.0 |
| My Courses | ✅ | 1.0 |
| Search | ✅ | 0.5 |
| **TOTAL** | ✅ | **8.0** |

---

**All Tests Should PASS ✅**
