# 🛒 ShopEasy — E-Commerce Backend API

A production-style e-commerce backend built using **Spring Boot** with secure JWT authentication, layered architecture, and full CRUD functionality for users, products, carts, and orders.

This project is designed to simulate a real-world e-commerce backend system and follows clean architecture principles.

⚠️ Frontend (React) will be added later.

---

## 📁 Project Structure

```
ecommerce/
├── backend/                          # Spring Boot Application (CURRENTLY AVAILABLE)
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/ecommerce/
│       │   ├── EcommerceApplication.java
│       │   ├── config/
│       │   │   └── SecurityConfig.java
│       │   ├── controller/
│       │   │   ├── AuthController.java
│       │   │   ├── CategoryController.java
│       │   │   ├── ProductController.java
│       │   │   ├── CartController.java
│       │   │   └── OrderController.java
│       │   ├── dto/
│       │   │   ├── ApiResponse.java
│       │   │   ├── AuthDto.java
│       │   │   ├── ProductDto.java
│       │   │   ├── CategoryDto.java
│       │   │   ├── CartDto.java
│       │   │   └── OrderDto.java
│       │   ├── exception/
│       │   │   ├── GlobalExceptionHandler.java
│       │   │   ├── ResourceNotFoundException.java
│       │   │   ├── BadRequestException.java
│       │   │   └── ConflictException.java
│       │   ├── model/
│       │   │   ├── User.java
│       │   │   ├── Category.java
│       │   │   ├── Product.java
│       │   │   ├── Cart.java
│       │   │   ├── CartItem.java
│       │   │   ├── Order.java
│       │   │   └── OrderItem.java
│       │   ├── repository/
│       │   │   ├── UserRepository.java
│       │   │   ├── CategoryRepository.java
│       │   │   ├── ProductRepository.java
│       │   │   ├── CartRepository.java
│       │   │   ├── CartItemRepository.java
│       │   │   └── OrderRepository.java
│       │   ├── security/
│       │   │   ├── JwtUtils.java
│       │   │   ├── JwtAuthenticationFilter.java
│       │   │   ├── JwtAuthEntryPoint.java
│       │   │   └── UserDetailsServiceImpl.java
│       │   └── service/
│       │       ├── AuthService.java / impl/AuthServiceImpl.java
│       │       ├── CategoryService.java / impl/CategoryServiceImpl.java
│       │       ├── ProductService.java / impl/ProductServiceImpl.java
│       │       ├── CartService.java / impl/CartServiceImpl.java
│       │       └── OrderService.java / impl/OrderServiceImpl.java
│       └── resources/
│           ├── application.properties
│           └── schema.sql
│
├── frontend/                         # React Application (NOT ADDED YET)
│
└── ShopEasy_API.postman_collection.json
```

---

## 🗄️ Entity Relationship

```
User (1) ──── (1) Cart ──── (N) CartItem ──── (N) Product
  │
  └── (N) Order ──── (N) OrderItem ──── (N) Product
                                            │
Product ──── (N) Category
```

---

## 🛠️ Prerequisites

| Tool | Version |
|-----|--------|
| Java | 21 |
| Maven | 3.8+ |
| MySQL | 8.0+ |
| Node.js | Required later for frontend |
| npm | Required later for frontend |

---

## 🚀 Setup & Run

### Step 1 — Database Setup

Create database in MySQL:

```sql
CREATE DATABASE IF NOT EXISTS ecommerce_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

Run schema file:

```bash
mysql -u root -p ecommerce_db < backend/src/main/resources/schema.sql
```

---

### Step 2 — Configure Backend

Open:

```
backend/src/main/resources/application.properties
```

Add:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

app.jwt.secret=${JWT_SECRET}
app.jwt.expiration=86400000
```

Set environment variables in your system:

```
DB_USERNAME
DB_PASSWORD
JWT_SECRET
```

---

### Step 3 — Run Backend

Go to backend folder:

```bash
cd backend
```

Build and run:

```bash
mvn clean install
mvn spring-boot:run
```

OR run JAR:

```bash
mvn clean package -DskipTests
java -jar target/ecommerce-backend-1.0.0.jar
```

---

## 🔑 API Endpoints

### Authentication

| Method | URL                | Auth   | Description             |
|--------|--------------------|--------|-------------------------|
| POST   | /api/auth/register | Public | Register new user       |
| POST   | /api/auth/login    | Public | Login & get JWT token   |

---

### Categories

| Method | URL                     | Auth  | Description           |
|--------|-------------------------|-------|-----------------------|
| GET    | /api/categories         | Public | List all categories  |
| GET    | /api/categories/:id     | Public | Get category by ID   |
| POST   | /api/categories         | Admin  | Create category      |
| PUT    | /api/categories/:id     | Admin  | Update category      |
| DELETE | /api/categories/:id     | Admin  | Delete category      |

---

### Products

| Method | URL                                  | Auth   | Description                  |
|--------|--------------------------------------|--------|------------------------------|
| GET    | /api/products?page=0&size=12         | Public | Paginated product list       |
| GET    | /api/products/:id                    | Public | Get product by ID            |
| GET    | /api/products/category/:id           | Public | Products by category         |
| GET    | /api/products/search?keyword=        | Public | Search products              |
| POST   | /api/products                        | Admin  | Create product               |
| PUT    | /api/products/:id                    | Admin  | Update product               |
| DELETE | /api/products/:id                    | Admin  | Soft-delete product          |

---

### Cart

| Method | URL                   | Auth          | Description                  |
|--------|-----------------------|---------------|------------------------------|
| GET    | /api/cart             | Authenticated | Get user's cart              |
| POST   | /api/cart/items       | Authenticated | Add item to cart             |
| PUT    | /api/cart/items/:id   | Authenticated | Update item quantity         |
| DELETE | /api/cart/items/:id   | Authenticated | Remove item                  |
| DELETE | /api/cart             | Authenticated | Clear entire cart            |

---

### Orders

| Method | URL                        | Auth          | Description                  |
|--------|----------------------------|---------------|------------------------------|
| POST   | /api/orders                | Authenticated | Place order from cart        |
| GET    | /api/orders                | Authenticated | Order history                |
| GET    | /api/orders/:id            | Authenticated | Get order by ID              |
| PATCH  | /api/orders/:id/cancel     | Authenticated | Cancel order                 |

---

### ✅ API Base URL

```
http://localhost:8080
```

---

## 🔑 Main Features

- JWT Authentication
- Role-based access (Admin / Customer)
- Product & Category management
- Cart management
- Order placement
- Secure password hashing (BCrypt)
- Global exception handling
- Layered architecture

---
## 🧪 API Testing

Import `ShopEasy_API.postman_collection.json` into Postman to test APIs.

---
=
## 📝 Sample Request / Response

### Login

**POST /api/auth/login**

#### Request

```json
{
  "email": "admin@ecommerce.com",
  "password": "admin123"
}
```

#### Response

```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "JWT_TOKEN",
    "type": "Bearer",
    "userId": 1,
    "email": "admin@ecommerce.com",
    "fullName": "Admin User",
    "role": "ADMIN"
  }
}
```

---

## 👨‍💻 Author

**Jeeban Pradeep Panda**
