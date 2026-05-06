# 🛒 Supermarket API

> REST API for managing sales, branches and products of a fictitious supermarket chain.

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.x-green)
![H2](https://img.shields.io/badge/Database-H2-blue)
![Status](https://img.shields.io/badge/status-active-brightgreen)

## 📌 About

This project simulates the backend of a supermarket chain,
exposing RESTful endpoints to manage:

- **Sales** — create and track sales transactions
- **Branches** — manage store locations
- **Products** — product catalog with pricing

Built with Spring Boot, using DTOs for data transfer,
entity relationships (JPA/Hibernate), and H2 as in-memory database.

## 🛠️ Technologies

| Technology     | Version | Purpose              |
|----------------|---------|----------------------|
| Java           | 21      | Main language        |
| Spring Boot    | 4.x     | Framework            |
| Spring Data JPA| -       | ORM / Persistence    |
| H2 Database    | -       | In-memory database   |
| Maven          | -       | Build tool           |

## 🚀 How to run

### Prerequisites
- Java 17+
- Maven
- Postman

### Steps
```bash
# Clone the repository
git clone https://github.com/carlosdequeirozdev/API-Supermercado.git

# Navigate to folder
cd API-Supermercado

# Run the application
./mvnw spring-boot:run

```

The API will be available at: `http://localhost:8080`
H2 Console: `http://localhost:8080/h2-console`
username= `sa`
password= ` `

## 🗂️ Entity Diagram

```
Branch (1) ──────< (N) Product
Branch (1) ──────< (N) Sale
Sale   (N) >──────(1) Product
```
## 📬 API Endpoints
### Use Postman app to validate the endpoints

[![Run in Postman](https://run.pstmn.io/button.svg)](https://carlos-dequeiroz-dev-8317558.postman.co/workspace/Carlos's-Workspace~a6c8dc96-e945-4dba-8405-d92d19d2e100/request/53954451-b5962f94-7533-49bb-b2d4-41c6d792511d?action=share&creator=53954451)