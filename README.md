# 🚀 VeloceMart: High-Performance Product Marketplace

**VeloceMart** is a full-stack, enterprise-grade product listing solution built for the selection round. It solves the core problem of handling large-scale product catalogs by utilizing advanced server-side filtering, dynamic query building, and a high-performance glassmorphism UI.

---

## 🛠️ Technical Specifications
This project is built using the latest industry-standard specifications:
* **Backend:** Java 22 & Spring Boot 4.0.4 (Maven)
* **Database:** MySQL 8.0
* **Frontend:** Vanilla JS, CSS3, HTML5
* **Core Dependencies:** Spring Web, Spring Data JPA, MySQL Driver, Lombok

---

## ✨ Key Engineering Highlights

### 1. Architectural Efficiency (Task 3 Requirement)
Instead of "brute-force" frontend filtering, I implemented **JPA Specifications (Criteria API)**. 
* **The Problem:** Large datasets cause browser lag if filtered on the client side.
* **The Solution:** VeloceMart builds SQL queries dynamically on the server. Only the filtered result set is sent over the network, ensuring the app stays fast even with 10,000+ products.

### 2. High-Performance UI
The frontend is engineered for a "Zero-Lag" experience:
* **Debouncing:** API calls are delayed by 200ms during typing to prevent server spam.
* **Document Fragments:** Batch-rendering product cards to ensure 60fps scrolling.
* **Skeleton Loaders:** Providing instant visual feedback while data is fetched asynchronously.

### 3. Database & Seeding
The system includes a `DataSeeder` that automatically populates the MySQL database with **80 unique products** across 4 categories (Electronics, Clothing, Books, Home & Garden) upon the first successful boot.

---

## 🏗️ Folder Structure
```text
Bidyut_project/
├── src/main/java/com/example/demo/
│   ├── controller/      # REST API Endpoints
│   ├── model/           # JPA Entities (Database Schema)
│   ├── repository/      # Data Access Layer
│   ├── specification/   # Dynamic Filtering Logic
│   └── config/          # Database Seeding & Security
├── src/main/resources/
│   ├── static/          # Frontend (index.html)
│   └── application.properties
└── pom.xml              # Maven Dependencies
```

---

## 🚀 How to Run locally

### 1. Database Setup
Ensure MySQL is running and execute:
```sql
CREATE DATABASE marketplace_db;
```

### 2. Backend Configuration
Update `src/main/resources/application.properties` with your credentials:
```properties
server.port=8081
spring.datasource.url=jdbc:mysql://localhost:3306/marketplace_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
```

### 3. Run Application
Run the `DemoApplication.java` from IntelliJ or your terminal. The app will be available at:
`http://localhost:8081/index.html`

---

**Developed by:** Nishit Sharma  
**University:** Medicaps University, Indore  
**Passion:** Backend Development & Scalable Systems

---

