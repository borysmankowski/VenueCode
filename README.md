# 🏟️ Event & Venue Management System

A robust Spring Boot application for managing **venues** and **events**, with intelligent validation, pagination, and comprehensive test coverage to ensure data integrity and performance.

---

## 🌟 Overview

The **Event & Venue Management System** allows users to register venues and schedule future events at those venues.  
Each venue has its own capacity and unique code, while events are validated and linked to existing venues.  
The system ensures that events are **properly validated** (e.g., valid date, non-negative price, and respect for capacity limits) and **efficiently retrieved** with pagination.

This project demonstrates strong backend design practices with **clean architecture**, **validation layers**, and **comprehensive testing (unit & integration)** using **Spring Boot Test** and an isolated **H2 in-memory database**.

---

## ✨ Key Features

### 🏠 Venue Management
- Add new venues with:
  - **Name**
  - **Code**
  - **Capacity**
- Retrieve all venues with pagination.
- For each venue, display:
  - **Name**
  - **Code**
  - **Capacity**
  - **Number of associated events**

### 🎟️ Event Management
- Create events with:
  - **Name**
  - **Date**
  - **Price**
  - **Number of Attendees**
  - **Venue Code**
- Retrieve all events with pagination.

### 🧩 Business Rules & Validation
- Event **date cannot be in the past**.
- Event **price cannot be negative**.
- Number of attendees **cannot exceed venue capacity**.
- Venue **must exist** before creating an event.

### 🧪 Testing
- **Unit Tests** for service and controller layers:
  - Validates input and verifies correct flow with mock dependencies.
- **Integration Tests** with an **isolated H2 database**:
  - Ensures database-level correctness.
  - Uses `@SpringBootTest` and `@AutoConfigureTestDatabase`.
- Ensures:
  - Proper pagination via `Pageable` and `@PageableDefault`
  - No **N+1 query problems**
  - Clean logs (no WARN-level ORM issues)

---

## 🛠️ Tech Stack

| Technology | Purpose |
|-------------|----------|
| **Java 17** | Core language |
| **Spring Boot 3.1.4** | Application framework |
| **Spring Data JPA** | ORM and database access |
| **Spring Boot Validation / Hibernate Validator 7.0.2.Final** | Input validation |
| **H2 Database** | In-memory test database |
| **Lombok** | Boilerplate reduction |
| **JUnit / Mockito / Spring Boot Test** | Testing and mocking |
| **Maven** | Build automation |

---

## 🧱 Architecture

- **Controller Layer** – Exposes RESTful endpoints for venues and events.  
- **Service Layer** – Handles business logic, validation, and interactions between entities.  
- **Repository Layer** – Manages persistence via Spring Data JPA.  
- **DTO & Mapper Layer** – Converts entities to DTOs for clean API responses.  
- **Validation Layer** – Applies business rules and constraints.  
