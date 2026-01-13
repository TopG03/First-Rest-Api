# Spring Boot REST API – Product Service

## Project Description
This project is a Spring Boot REST API application developed using Java and the Spring Framework.
The application provides full CRUD (Create, Read, Update, Delete) functionality for managing
products.

The project demonstrates RESTful API design, request validation, exception handling,
database integration, and API testing using Postman.

The application was created as part of a university assignment.

---

## Technologies Used
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- H2 In-Memory Database
- Maven
- Postman

---

## Project Structure
The project follows the standard Spring Boot structure:

- `src/main/java` – Java source code (controllers, services, repositories, entities)
- `src/main/resources` – application configuration files
- `src/main/resources/application.properties` – database and JPA configuration
- `screenshots` – screenshots used in this README
- `pom.xml` – Maven configuration file

---

## Database Configuration (H2)

The application uses an H2 in-memory database.
The configuration is defined in:

![Update Product](screenshots/(H2 login screen).png)
![Update Product](screenshots/(H2 table structure).png)
`src/main/resources/application.properties`
## Application Functionality (CRUD API)
1. Create Product

HTTP Method: POST
Endpoint:
http://localhost:8080/products
![Create Product](screenshots/java.api.assign(post products).png)
Description:
Creates a new product and stores it in the database.

2. Get All Products

HTTP Method: GET
Endpoint:
http://localhost:8080/products
![Get Products](screenshots/java.api.assign(Get products).png)
Description:
Returns a list of all products stored in the database.

3. Get Product by ID

HTTP Method: GET
Endpoint:
http://localhost:8080/products/{id}
![Get Products](screenshots/java.api.assign(Get products).png)

Description:
Returns a single product based on the provided ID.
4. Update Product

HTTP Method: PUT
Endpoint:
http://localhost:8080/products/{id}
{
"name": "Updated Phone",
"price": 899.99
}
Description:
Updates an existing product’s details.
![Update Product](screenshots/java.api.assign(put products).png)

5. Delete Product

HTTP Method: DELETE
Endpoint:http://localhost:8080/products/{id}
Description:
Deletes a product by ID.
![Delete Product](screenshots/java.api.assign(delete products).png)

API Testing with Postman

All endpoints were tested using Postman to ensure correct API behavior.

POST request successfully creates a product

GET request returns product data

PUT request updates product information

DELETE request removes the product

Proper HTTP status codes are returned


##NOTES

Product validation is handled using @Valid

Global exceptions are managed using a GlobalExceptionHandler

Database tables are created automatically on application startup

The H2 database is reset when the application stops
### Key Configuration
```properties
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
---


Author

Emmanuel Jonasi
Student ID: 73942