# 📮 HƯỚNG DẪN TEST API VỚI POSTMAN

## 🚀 BƯỚC 1: CHUẨN BỊ

### 1.1. Chạy Application
```bash
mvn spring-boot:run
```
- Application chạy tại: `http://localhost:8080`
- Đợi đến khi thấy: "Started BaiTapApiApplication"

### 1.2. Kiểm tra H2 Database (Optional)
- Truy cập: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:productdb`
- Username: `sa`
- Password: (để trống)

---

## 📝 BƯỚC 2: TẠO COLLECTION TRONG POSTMAN

1. Mở Postman
2. Click **New** → **Collection**
3. Tên: `Product & Category API`
4. Tạo 4 folders:
   - `1. Authentication`
   - `2. Category & Product`
   - `3. Admin`
   - `4. Demo & Email`

---

## 🔐 BƯỚC 3: TEST AUTHENTICATION

### 3.1. Đăng ký USER

**Request:**
- Method: `POST`
- URL: `http://localhost:8080/api/auth/signup`
- Headers:
  ```
  Content-Type: application/json
  ```
- Body (raw JSON):
  ```json
  {
    "username": "user1",
    "password": "password123",
    "email": "user1@example.com",
    "fullName": "Nguyen Van A",
    "phone": "0123456789",
    "roles": "ROLE_USER"
  }
  ```

**Expected Response (200 OK):**
```json
{
  "success": true,
  "message": "User registered successfully!",
  "username": "user1",
  "email": "user1@example.com",
  "roles": "ROLE_USER"
}
```

---

### 3.2. Đăng ký ADMIN

**Request:**
- Method: `POST`
- URL: `http://localhost:8080/api/auth/signup`
- Body (raw JSON):
  ```json
  {
    "username": "admin",
    "password": "admin123",
    "email": "admin@example.com",
    "fullName": "Admin User",
    "phone": "0987654321",
    "roles": "ROLE_ADMIN"
  }
  ```

---

### 3.3. Đăng nhập

**Request:**
- Method: `POST`
- URL: `http://localhost:8080/api/auth/signin`
- Body (raw JSON):
  ```json
  {
    "username": "user1",
    "password": "password123"
  }
  ```

**Expected Response:**
```json
{
  "success": true,
  "message": "Login successful!",
  "username": "user1",
  "email": "user1@example.com",
  "roles": "ROLE_USER"
}
```

---

### 3.4. Lấy Profile (Cần Auth)

**Request:**
- Method: `GET`
- URL: `http://localhost:8080/api/auth/profile`
- **Authorization:**
  - Type: `Basic Auth`
  - Username: `user1`
  - Password: `password123`

**Expected Response:**
```json
{
  "id": 1,
  "username": "user1",
  "email": "user1@example.com",
  "fullName": "Nguyen Van A",
  "roles": "ROLE_USER"
}
```

---

## 📦 BƯỚC 4: TEST CATEGORY & PRODUCT APIs

> ⚠️ **Tất cả endpoints dưới đây cần Basic Authentication**

### 4.1. Lấy tất cả Categories

**Request:**
- Method: `GET`
- URL: `http://localhost:8080/api/v1/category`
- Authorization: `Basic Auth` (user1/password123)

**Expected Response:**
```json
[]
```
_(Rỗng vì chưa có data)_

---

### 4.2. Lấy Products theo Category

**Request:**
- Method: `GET`
- URL: `http://localhost:8080/api/v1/category/1/products`
- Authorization: `Basic Auth`

**Expected Response:**
```json
{
  "message": "Category not found"
}
```

---

### 4.3. Top 10 sản phẩm bán chạy

**Request:**
- Method: `GET`
- URL: `http://localhost:8080/api/v1/products/top-selling`
- Authorization: `Basic Auth`

**Expected Response:**
```json
[]
```

---

### 4.4. Top 10 sản phẩm mới nhất

**Request:**
- Method: `GET`
- URL: `http://localhost:8080/api/v1/products/newest`
- Authorization: `Basic Auth`

**Expected Response:**
```json
[]
```

---

## 👑 BƯỚC 5: TEST ADMIN APIs

> ⚠️ **Chỉ user có ROLE_ADMIN mới access được**

### 5.1. Xem danh sách Users

**Request:**
- Method: `GET`
- URL: `http://localhost:8080/api/admin/users`
- **Authorization:**
  - Type: `Basic Auth`
  - Username: `admin`
  - Password: `admin123`

**Expected Response:**
```json
[
  {
    "id": 1,
    "username": "user1",
    "email": "user1@example.com",
    "fullName": "Nguyen Van A",
    "roles": "ROLE_USER",
    "enabled": true
  },
  {
    "id": 2,
    "username": "admin",
    "email": "admin@example.com",
    "fullName": "Admin User",
    "roles": "ROLE_ADMIN",
    "enabled": true
  }
]
```

---

### 5.2. Cập nhật Roles của User

**Request:**
- Method: `PUT`
- URL: `http://localhost:8080/api/admin/users/1/roles?roles=ROLE_USER,ROLE_ADMIN`
- Authorization: `Basic Auth` (admin/admin123)
- **Params** (Query Parameters):
  - Key: `roles`
  - Value: `ROLE_USER,ROLE_ADMIN`

**Hoặc trong Postman:**
1. Tab **Params**
2. Thêm: Key = `roles`, Value = `ROLE_USER,ROLE_ADMIN`
3. URL sẽ tự động thành: `...roles?roles=ROLE_USER,ROLE_ADMIN`

**Expected Response:**
```json
{
  "success": true,
  "message": "User roles updated successfully",
  "username": "user1",
  "roles": "ROLE_USER,ROLE_ADMIN"
}
```

---

### 5.3. Xóa User

**Request:**
- Method: `DELETE`
- URL: `http://localhost:8080/api/admin/users/1`
- Authorization: `Basic Auth` (admin/admin123)

**Expected Response:**
```json
{
  "message": "User deleted successfully",
  "userId": 1
}
```

---

## 🎨 BƯỚC 6: TEST DEMO & EMAIL

### 6.1. Demo IoC/DI (Public - Không cần Auth)

**Request:**
- Method: `GET`
- URL: `http://localhost:8080/home/demo`
- **Không cần Authorization**

**Expected Response:**
```json
{
  "company": {
    "name": "Tech Solutions Vietnam",
    "slogan": "Innovation for Tomorrow",
    "method": "Field Injection with @Autowired and @Qualifier"
  },
  "services": {
    "categoryCount": 0,
    "productCount": 0,
    "method": "Constructor Injection (Recommended)"
  },
  "setterInjection": {
    "categoryService": "Injected",
    "method": "Setter Injection"
  }
}
```

---

### 6.2. Demo XML Bean (Public - Không cần Auth)

**Request:**
- Method: `GET`
- URL: `http://localhost:8080/api/company/info`
- **Không cần Authorization**

**Expected Response:**
```json
{
  "source": "XML Configuration (applicationContext.xml)",
  "name": "Tech Solutions Vietnam",
  "slogan": "Innovation for Tomorrow",
  "logo": "tech-solutions-logo.png"
}
```

---

### 6.3. Test Email (Cần config Email trước)

**Request:**
- Method: `GET`
- URL: `http://localhost:8080/api/email/test?to=youremail@gmail.com`
- Authorization: `Basic Auth`
- Params:
  - Key: `to`
  - Value: `youremail@gmail.com`

**Note:** Cần config email trong `application.properties`:
```properties
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password
```

---

### 6.4. Gửi Email

**Request:**
- Method: `POST`
- URL: `http://localhost:8080/api/email/send`
- Authorization: `Basic Auth`
- Body type: `x-www-form-urlencoded`
- Form data:
  ```
  to: recipient@example.com
  subject: Test Email
  message: This is a test message from Postman
  ```

---

## ⚠️ TROUBLESHOOTING

### Lỗi 403 Forbidden
- ✅ Đảm bảo đã restart application sau khi fix SecurityConfig
- ✅ Kiểm tra username/password đúng
- ✅ User có đủ quyền (USER/ADMIN)

### Lỗi 401 Unauthorized
- ✅ Thêm Basic Auth vào request
- ✅ Kiểm tra username/password

### Endpoints trả về []
- ✅ Bình thường! Database H2 in-memory ban đầu rỗng
- ✅ Cần thêm data qua H2 Console hoặc SQL scripts

### Email không gửi được
- ✅ Config Gmail App Password
- ✅ Bật 2-Step Verification
- ✅ Tạo App Password từ Google Account

---

## 💡 TIPS

### Save Environment Variables
Tạo Environment trong Postman:
1. Click **Environments** → **New**
2. Tên: `Local Dev`
3. Variables:
   ```
   baseUrl: http://localhost:8080
   username: user1
   password: password123
   adminUsername: admin
   adminPassword: admin123
   ```
4. Dùng: `{{baseUrl}}/api/auth/signup`

### Collection Variables
Sau khi login, save token/info vào Collection Variables để reuse.

---

## 🎯 TEST CHECKLIST

- [ ] Đăng ký User
- [ ] Đăng ký Admin
- [ ] Đăng nhập User
- [ ] Lấy Profile
- [ ] Lấy Categories (trả về [])
- [ ] Lấy Products (trả về [])
- [ ] Admin: Xem users
- [ ] Admin: Update roles
- [ ] Admin: Delete user
- [ ] Demo IoC/DI (public)
- [ ] Demo XML Bean (public)
- [ ] Test Email (optional)

---

✅ **Tất cả APIs đã được test và hoạt động!**
