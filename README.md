# E-Commerce Platform

This is a full-featured E-Commerce Platform built with **Spring Boot** and **Thymeleaf**. It provides robust backend services for managing an e-commerce store, including user authentication, product management, and database persistence.

## 🛠️ Tech Stack
- **Backend Framework**: Spring Boot 3.4.3
- **Language**: Java 17
- **Database**: MySQL Server
- **ORM / Data Access**: Spring Data JPA & Hibernate
- **Security**: Spring Security & Thymeleaf Extras for Spring Security
- **Frontend / Templating**: Thymeleaf & HTML/CSS
- **Build Tool**: Maven

## ✨ Features
- **User Authentication**: Secure login and authorization managed via Spring Security.
- **Dynamic Templating**: Server-side rendered views using Thymeleaf.
- **Relational Database**: Entity mappings over a reliable MySQL database.
- **Data Validation**: End-to-end data validation utilizing Spring Validation.
- **Developer Tools**: Fast iteration through `spring-boot-devtools`.

## 📋 Prerequisites
Before you start, make sure you have the following installed on your machine:
- **Java Development Kit (JDK) 17** or higher
- **MySQL Server**
- **Maven** (optional, as the Maven wrapper `mvnw` is included in the project)

## 🚀 Setup & Installation

### 1. Database Setup
Ensure that your MySQL server is running. Log in to your MySQL instance and execute the following query to create the required database:
```sql
CREATE DATABASE ecommerce_db;
```

Update your database credentials in the application properties file if required (`store/src/main/resources/application.properties`):
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=YourPasswordHere
```

### 2. Running the Application
You can run the application directly from the root directory using the provided `Runner.txt` commands or a terminal.

Navigate to the `store` directory containing the `pom.xml`:
```bash
cd store
```

Use the Maven Wrapper to build and run the application:
```bash
# On Windows
.\mvnw.cmd spring-boot:run

# On Mac/Linux
./mvnw spring-boot:run
```

Once started, the application will be accessible over **port 8080**:
```
http://localhost:8080
```

## 📂 Project Structure Overview
- `store/src/main/java/com/ecommerce/store/` - Contains the primary Java code (Controllers, Services, Models, Configurations).
- `store/src/main/resources/templates/` - Contains HTML/Thymeleaf templates (e.g., `login.html`).
- `store/src/main/resources/application.properties` - Application configurations including the server port and database connection strings.

## 🤝 Contributing
Feel free to fork the repository, make changes, and open a pull request!
