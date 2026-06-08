# 🚀 Spring Boot RESTful Web Services

A simple **CRUD (Create, Read, Update, Delete) REST API** built using **Spring Boot** and **Spring Data JPA**. This project demonstrates how to create RESTful web services and test them using Postman.

---

## 📌 Features

✅ Create new records using HTTP POST
✅ Retrieve records using HTTP GET
✅ Update existing records using HTTP PUT
✅ Delete records using HTTP DELETE
✅ RESTful API implementation using Spring Boot
✅ Database integration with Spring Data JPA
✅ API testing with Postman

---

## 🛠 Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* Postman

---

## 📚 Concepts Covered

* RESTful Web Services
* CRUD Operations
* Controller Layer
* Service Layer
* Repository Layer
* Dependency Injection
* Spring Boot Auto Configuration
* Spring Data JPA
* API Testing with Postman

---

## 📂 Project Structure

```text
src
├── main
│   ├── java
│   │   └── in.sk.main
│   │       ├── controller
│   │       ├── service
│   │       ├── repository
│   │       ├── entity
│   │       └── SpringBootRestfulWsApplication.java
│   │
│   └── resources
│       ├── application.properties
│
└── test
```

---

## 🔄 CRUD Operations

### Create Record

```http
POST /api/...
```

Adds a new record to the database.

---

### Get Record(s)

```http
GET /api/...
```

Retrieves records from the database.

---

### Update Record

```http
PUT /api/...
```

Updates an existing record.

---

### Delete Record

```http
DELETE /api/...
```

Removes a record from the database.

---

## ▶️ Running the Application

### Clone the Repository

```bash
git clone https://github.com/SagarKirtakar/Spring-Boot-Restful-Web-Services.git
```

### Navigate to Project Directory

```bash
cd Spring-Boot-Restful-Web-Services
```

### Run the Application

```bash
mvn spring-boot:run
```

or run:

```bash
SpringBootRestfulWsApplication.java
```

---

## 🧪 Testing APIs

The APIs can be tested using:

* Postman
* Thunder Client
* Insomnia

Example HTTP Methods:

* GET
* POST
* PUT
* DELETE

---

## 🎯 Learning Outcomes

This project helped me understand:

* How REST APIs work
* Building CRUD applications with Spring Boot
* Using Spring Data JPA for database operations
* Layered Architecture (Controller → Service → Repository)
* Dependency Injection
* API Testing with Postman

---

## 📖 Future Improvements

* Exception Handling
* Validation using Bean Validation
* Swagger/OpenAPI Documentation
* Pagination and Sorting
* DTO Pattern
* Spring Security and JWT Authentication

---

## 👨‍💻 Author

**Sagar Kirtakar**

🔗 GitHub:
https://github.com/SagarKirtakar

---

⭐ If you found this project useful, consider giving it a star!
