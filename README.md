# 🛒 E-Commerce Platform

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.4.5-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-005F0F?style=for-the-badge&logo=thymeleaf&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

A full-featured E-Commerce Platform built with **Spring Boot** and **Thymeleaf**. It provides robust backend services and server-side rendered views for managing an online store—including user authentication, product management, end-to-end validation, and relational database persistence.

---

## ✨ Features

- **🔐 User Authentication & Authorization:** Secure login, role-based access control, and session management powered by Spring Security and Thymeleaf Security Extras.
- **🖥️ Dynamic Server-Side Rendering:** Clean, responsive views rendered server-side using Thymeleaf templates and HTML/CSS.
- **🗄️ Relational Data Persistence:** Structured entity mappings and repository management backed by MySQL, Spring Data JPA, and Hibernate.
- **✅ Input Validation:** End-to-end data validation using Spring Validation to enforce data integrity.
- **⚡ Fast Development Workflow:** Integrated `spring-boot-devtools` for rapid local iteration and live reloads.

---

## 🛠️ Tech Stack

| Layer | Technology |
| :--- | :--- |
| **Language** | Java 17 |
| **Backend Framework** | Spring Boot 3.4.5 |
| **Security** | Spring Security & Thymeleaf Extras for Spring Security |
| **ORM / Data Access** | Spring Data JPA & Hibernate |
| **Database** | MySQL Server |
| **Frontend / Templating** | Thymeleaf, HTML5, CSS3 |
| **Build Tool** | Maven (Wrapper included) |

---

## 📂 Project Structure

```text
E-commerce-Platform/
└── store/
    ├── src/
    │   └── main/
    │       ├── java/com/ecommerce/store/
    │       │   ├── controller/     # Request handlers & view routing
    │       │   ├── service/        # Business logic layer
    │       │   ├── model/          # JPA entities & domain models
    │       │   └── config/         # Spring Security & app configurations
    │       └── resources/
    │           ├── templates/      # Thymeleaf HTML views (e.g., login.html)
    │           └── application.properties  # DB connection & server port config
    ├── mvnw / mvnw.cmd             # Maven Wrapper executables
    └── pom.xml                     # Project dependencies & build config\
```
---

## 📋 Prerequisites

Make sure you have the following installed before running the project locally:

- **Java Development Kit (JDK) 17** or higher
- **MySQL Server**
- **Maven** *(optional — the project includes the `mvnw` wrapper)*

---

## 🚀 Setup & Installation

### 1. Clone the Repository
```bash
git clone [https://github.com/01Anon/E-commerce-Platform.git](https://github.com/01Anon/E-commerce-Platform.git)
cd E-commerce-Platform/store
```

### 2. Configure the Database
Ensure your MySQL server is running, then log in and create the database:
```sql
CREATE DATABASE ecommerce_db;
```

Update your database credentials in `store/src/main/resources/application.properties` if required:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=yourpasswordhere
```

### 3. Build & Run the Application
Use the included Maven Wrapper from the `store/` directory:

```bash
# On Windows
.\mvnw.cmd spring-boot:run

# On macOS / Linux
./mvnw spring-boot:run
```

Once started, open your browser and navigate to:
```text
http://localhost:8080
```

---

## 🤝 Contributing

Contributions are welcome! Feel free to fork the repository, create a feature branch, commit your changes, and open a Pull Request.

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request
