# 📦 Product & Category Management API
> Spring Boot REST API Backend cho Android App

## 🚀 Chạy ứng dụng

```bash
mvn clean install
mvn spring-boot:run
```

**Truy cập:** http://localhost:8080

## 🔐 API Endpoints

### Authentication
POST /api/auth/signup    - Đăng ký
POST /api/auth/signin    - Đăng nhập
GET  /api/auth/profile   - Thông tin user

### Category & Products
GET /api/v1/category                - Danh sách danh mục
GET /api/v1/category/{id}/products  - Sản phẩm theo danh mục
GET /api/v1/products/top-selling    - Top 10 bán chạy
GET /api/v1/products/newest         - Top 10 mới nhất

### Admin (Role: ADMIN)
GET    /api/admin/users            - Danh sách users
DELETE /api/admin/users/{id}       - Xóa user
PUT    /api/admin/users/{id}/roles - Cập nhật roles

### Email & IoC/DI Demo
POST /api/email/send       - Gửi email
GET  /home/demo            - Demo 3 cách DI
GET  /api/company/info     - Demo XML Bean

## 🧪 Test APIs

```bash
# Đăng ký
curl -X POST http://localhost:8080/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{"username":"user1","password":"pass123","email":"user1@test.com","roles":"ROLE_USER"}'

# Đăng nhập
curl -X POST http://localhost:8080/api/auth/signin \
  -H "Content-Type: application/json" \
  -d '{"username":"user1","password":"pass123"}'

# Lấy danh mục
curl http://localhost:8080/api/v1/category
```

## 🛠️ Công nghệ

- **Spring Boot 3.1.5** + **Java 17**
- **Spring Security** (BCrypt, UserDetailsService)
- **Spring Data JPA** + **H2/MySQL**
- **Spring Mail** (Gmail SMTP)
- **Lombok**

## 📋 Tính năng Spring

✅ **IoC & DI**: XML Bean, `@Component`, `@Service`, `@Autowired`, `@Qualifier`  
✅ **MVC**: `@RestController`, `@GetMapping`, `@PostMapping`, `@RequestMapping`  
✅ **Security**: BCryptPasswordEncoder, Method security (`@PreAuthorize`)  
✅ **File Upload**: `StandardServletMultipartResolver`  
✅ **Email**: `JavaMailSender` Bean

## ⚙️ Cấu hình

**H2 Console**: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:productdb`
- Username: `sa`

**MySQL** (production):
properties
spring.datasource.url=jdbc:mysql://localhost:3306/product_db
spring.datasource.username=root
spring.datasource.password=your_password

**Email** (Gmail):
properties
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password

**IoStar Technology** - Spring Boot Training Project