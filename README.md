# Clarity Tattoo — Premium Tattoo Shop Web Application

A full-stack, production-ready tattoo studio web application built with **Java Spring Boot** and **Thymeleaf**.

## Features

- 🎨 **Premium Landing Page** — Hero section, services, gallery, testimonials, contact
- 🖼️ **Explore Tattoos** — Dynamic gallery with image upload support
- 📅 **Online Booking** — Customers can book tattoos and upload reference images
- 📊 **Admin Dashboard** — Full CRUD for tattoos, bookings, testimonials, video reviews
- 🔐 **Secure Login** — Spring Security + JWT authentication
- 📧 **Email Notifications** — Professional booking confirmation/approval/rejection emails
- 📍 **Booking Status Tracking** — Customers track status by email or phone
- 🎯 **Custom Cursor** — Tattoo needle cursor with animations
- ✨ **Animated UI** — Floating elements, scroll reveal, marquee banner

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Java 17, Spring Boot 3.4.5 |
| Security | Spring Security + JWT |
| Database | MySQL + JPA/Hibernate |
| Frontend | Thymeleaf, HTML5, CSS3, JavaScript |
| Email | JavaMail (Gmail SMTP) |
| Build | Maven |

## Setup

### Prerequisites
- Java 17+
- MySQL 8+
- Maven

### 1. Clone the repository
```bash
git clone https://github.com/Laries21/Tattoo-shop-management.git
cd Tattoo-shop-management
```

### 2. Create MySQL database
```sql
CREATE DATABASE tattoo_shop_db;
```

### 3. Configure `application.properties`
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/tattoo_shop_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.mail.username=your_email@gmail.com
spring.mail.password=your_app_password
```

### 4. Create admin user in MySQL
```sql
INSERT INTO tattoo_shop_db.admin (username, password)
VALUES ('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lh9S');
-- Default password: karthi@321
```

### 5. Run the application
```bash
mvnw.cmd spring-boot:run
```

Visit: `http://localhost:8080`

## Admin Access
- URL: `http://localhost:8080/admin/login`
- Default credentials: `karthi` / `karthi@321`

## Project Structure
```
src/main/java/com/TATTOO_SHOP/
├── config/          # DataSeeder, WebConfig
├── controller/      # MVC + REST controllers
├── entity/          # JPA entities
├── exception/       # Global exception handler
├── repository/      # Spring Data JPA repositories
├── security/        # JWT filter, SecurityConfig
└── service/         # Business logic

src/main/resources/
├── static/css/      # style.css (design system)
├── static/js/       # app.js (animations, cursor)
└── templates/       # Thymeleaf HTML templates
```

---
*Designed & Developed by Ramesh Balu*
