# Travel Agency Booking & Checkout Service

A Spring Boot RESTful backend service powering a full-stack travel agency reservation and e-commerce application. Built with Java, Spring Data JPA, and MySQL, this service manages vacation packages, excursions, customer records, shopping carts, and order checkout workflows for an Angular single-page frontend.

---

## Tech Stack

* **Language:** Java 17
* **Framework:** Spring Boot 3 (Spring Web, Spring Data JPA, Spring Data REST)
* **ORM:** Hibernate
* **Database:** MySQL 8
* **Build Tool:** Maven
* **Frontend Integration:** Angular (CORS-enabled REST API)

---

## Architecture & Key Features

* **Relational Data Modeling:** Mapped complex entity relationships (`@OneToMany`, `@ManyToOne`, `@ManyToMany`) across customers, countries, divisions, vacations, excursions, carts, and cart items using JPA/Hibernate.
* **RESTful API Exposure:** Exposed CRUD endpoints via Spring Data REST repositories with Cross-Origin Resource Sharing (`@CrossOrigin`) configured for seamless frontend communication.
* **Checkout & Order Processing:** Implemented custom `CheckoutController` and `CheckoutService` layers using DTOs (`Purchase`, `PurchaseResponse`) to process multi-item carts, validate order data, persist transactions atomically (`@Transactional`), and generate unique UUID order tracking numbers.
* **Input Validation:** Added Jakarta Bean Validation constraints (`@NotBlank`, `@NotNull`, etc.) to enforce data integrity on customer and checkout payloads.
* **Database Seeding:** Created a startup `CommandLineRunner` component (`BootStrapData`) to programmatically populate initial customer records while preventing duplicate entries on restart.

---

## Project Structure

```text
src/main/java/com/example/demo
├── bootstrap/       # Database initialization and sample data seeding
├── config/          # REST configuration and CORS settings
├── controllers/     # Custom REST endpoints (e.g., CheckoutController)
├── dao/             # Spring Data JPA repositories
├── dto/             # Data Transfer Objects for purchase requests/responses
├── entities/        # JPA entities mapped to MySQL tables
└── services/        # Business logic and transaction handling
```

---

## Key API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/api/vacations` | Retrieve all available vacation packages |
| `GET` | `/api/excursions` | Retrieve all excursions or filter by vacation |
| `GET` | `/api/customers` | Retrieve customer profiles |
| `POST` | `/api/customers` | Create a new customer profile |
| `PUT` | `/api/customers/{id}` | Update an existing customer profile |
| `GET` | `/api/countries` | Retrieve supported countries |
| `GET` | `/api/divisions` | Retrieve states/provinces by country |
| `POST` | `/api/checkout/purchase` | Validate cart items, save order, and return tracking UUID |

---

## Getting Started

### Prerequisites
* Java Development Kit (JDK) 17+
* Maven 3.8+
* MySQL Server 8.0+

### Database Setup
1. Start your local MySQL server.
2. Create the target database schema and load the initial schema/seed SQL script:
   ```sql
   CREATE DATABASE IF NOT EXISTS `full-stack-ecommerce`;
   ```
3. Update `src/main/resources/application.properties` with your MySQL credentials:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/full-stack-ecommerce?useSSL=false&serverTimezone=UTC
   spring.datasource.username=YOUR_DB_USERNAME
   spring.datasource.password=YOUR_DB_PASSWORD
   spring.jpa.hibernate.ddl-auto=none
   ```

### Running the Application
1. Clone the repository:
   ```bash
   git clone https://github.com
   cd travel-booking-backend
   ```
2. Build and run the Spring Boot application:
   ```bash
   ./mvnw spring-boot:run
   ```
3. The backend API will be available at `http://localhost:8080/api`.

---

## Future Improvements
* Add Spring Security with JWT authentication for customer accounts and admin routes.
* Implement unit and integration tests using JUnit 5, Mockito, and Testcontainers.
* Containerize the application and MySQL database with Docker Compose for one-command deployment.
