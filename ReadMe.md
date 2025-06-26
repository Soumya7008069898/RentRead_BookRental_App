# RentRead - Online Book Rental System 📚

This is a Spring Boot-based RESTful API for an online book rental system called **RentRead**. It provides secure user authentication, role-based access control, book inventory management, and rental logic with constraints.

## 🔧 Tech Stack

- **Backend**: Spring Boot
- **Database**: MySQL (Database name: `test_db`)
- **Build Tool**: Gradle
- **Authentication**: Basic Auth (Admin/User roles)
- **Test**: : JUnit5, Mockito
- **Test Tool**: Postman, Python (for automated testing)

## 🚀 How to Run

1. Ensure MySQL is running and the database `test_db` exists.
2. Set up `application.properties` accordingly.
3. Run the application:

   ```bash
   ./gradlew bootRun
   ```

   4. Server starts at:

`	http://localhost:8081/`

## 🛠️ API Endpoints

### 🔐 Auth APIs

| Method | Endpoint         | Description        |
| ------ | ---------------- | ------------------ |
| POST   | `/auth/signup` | User/Admin signup  |
| POST   | `/auth/login`  | Login and get role |

### 📘 Book APIs (ADMIN only)

| Method | Endpoint             | Description             |
| ------ | -------------------- | ----------------------- |
| POST   | `/books`           | Create a new book       |
| PUT    | `/books/{book_id}` | Update an existing book |
| DELETE | `/books/{book_id}` | Delete a book           |

### 📗 Rental APIs (USER only)

| Method | Endpoint                                     | Description                  |
| ------ | -------------------------------------------- | ---------------------------- |
| POST   | `/rentals/users/{user_id}/books/{book_id}` | Rent a book                  |
| PUT    | `/rentals/{rental_id}`                     | Return a rented book         |
| GET    | `/rentals/active-rentals/users/{user_id}`  | Get active rentals of a user |

## 🔐 Roles & Permissions

| Role  | Permissions                             |
| ----- | --------------------------------------- |
| ADMIN | Can create, update, delete books        |
| USER  | Can rent & return books (max 2 at once) |

## 📦 Sample Credentials

* **Admin** : Role must be set to `"ADMIN"` during signup.
* **User** : Role is `"USER"` by default unless set to `"ADMIN"`.

## ⚠️ Error Handling

Returns meaningful HTTP responses:

* `400 Bad Request`: Validation or rental limit issues
* `403 Forbidden`: Unauthorized access
* `404 Not Found`: Missing resources

## 🧪 Testing

Unit and integration tests use JUnit5, Mockito, and MockMvc.

To run tests:

bash

```
./gradlew test
```

Tests included:

* `AuthServiceImplTest`
* `BookServiceImplTest`
* `RentalServiceImplTest`

## 📁 Directory Structure

com.crio.rent_read
│
├── Controller/
├── Service/
│   ├── Interface/
│   └── Implementation/
├── Repository/
├── DTO/
│   ├── RequestDTO/
│   └── ResponseDTO/
├── Entity/
│   └── Enum/
├── Mapper/
├── Exception/
├── RentReadApplication.java
│
└── test/
    └── Service/
        ├── AuthServiceImplTest.java
        ├── BookServiceImplTest.java
        └── RentalServiceImplTest.java
