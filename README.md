# TheSampleBankProject

A Spring Boot based banking backend application focused on implementing core banking workflows such as account handling, transaction processing, and transfer amount requests.

---

## 🚀 Project Status

🛠 Currently in Development  

The current focus of the project is implementing:
- Fund Transfer Workflow
- Transaction Handling
- Swagger/OpenAPI Documentation
- Validation & Exception Handling

---

## 📌 Features

### ✅ Current Features
- Spring Boot backend setup
- Maven project configuration
- Layered backend architecture
- REST API development structure
- Account creation workflow
- Credit & debit operations
- Balance enquiry APIs
- Transfer amount functionality

### 🚧 In Progress
- Transaction validation
- Transfer workflow optimization
- Swagger documentation
- Global exception handling

### 🔮 Planned Features
- Transaction history
- JWT Authentication
- Kafka Integration
- Docker Support
- Unit & Integration Testing

---

## 🛠 Tech Stack

### Backend
- Java
- Spring Boot
- Spring Web
- Spring Data JPA

### Build Tool
- Maven

### Database
- MySQL

### API Documentation
- Swagger / OpenAPI

### Version Control
- Git & GitHub

---

## 📂 Project Structure

```text
src/
 ├── main/
 │    ├── java/
 │    │     ├── controller/
 │    │     ├── service/
 │    │     ├── repository/
 │    │     ├── dto/
 │    │     ├── entity/
 │    │     ├── utils/
 │    │     ├── exception/
 │    │     └── config/
 │    │
 │    └── resources/
 │
 └── test/
```

---

## ⚙️ How to Run

### 1️⃣ Clone Repository

```bash
git clone https://github.com/Aryan283/TheSampleBankProject.git
```

### 2️⃣ Navigate to Project

```bash
cd TheSampleBankProject
```

### 3️⃣ Configure Database

Update your `application.properties` file:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/samplebank
spring.datasource.username=your_username
spring.datasource.password=your_password
```

---

### 4️⃣ Run Application

```bash
mvn spring-boot:run
```

---

## 🌐 API Access

Once the application starts successfully:

### Base URL

```text
http://localhost:8080
```

### Swagger UI

```text
http://localhost:8080/swagger-ui/index.html
```

External users/developers can:
- Access REST APIs
- Test endpoints directly from Swagger UI
- View request & response structures
- Explore API documentation

---

## 🔄 Backend Flow

```text
Client Request
      ↓
 Controller
      ↓
   Service
      ↓
 Repository
      ↓
   Database
```

---

## 🧠 Concepts Practiced

### Spring Boot
- REST APIs
- Dependency Injection
- Layered Architecture
- Service-Based Design

### Backend Development
- Request/Response Handling
- API Design
- Validation
- Exception Handling
- Transaction Processing

### SQL Concepts
- Joins
- Aggregations
- Transaction Queries

---

## 📌 Future Improvements

- JWT Authentication
- Kafka Event Streaming
- Docker Support
- Swagger Enhancements
- Unit & Integration Testing
- Microservices Architecture

---

## 👨‍💻 Author

Aryan Sharma  

Software Engineer | Java Backend Developer  

Open to Backend Development Opportunities
