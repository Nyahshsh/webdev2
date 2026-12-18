
# WebDev 2 - Week 2
## Spring Framework and Spring Boot Fundamentals

### Project Description

This project demonstrates the basic features of Spring Boot using Java and Maven. It includes Spring-managed beans, constructor dependency injection, externalized configuration, and a startup product report.

### How to Build

Run the following command:

```bash
./mvnw clean package
```

### How to Run

Run the following command:

```bash
./mvnw spring-boot:run
```

### Application Port

The application uses port 8082.

### Completed Tasks

**Task 1 - Spring Boot Project Setup**

Created a Spring Boot project using Maven, Java 17, and Spring Web.

**Task 2 - Service and Repository Beans**

Created Product, ProductRepository, and ProductService classes. The repository stores six products using an in-memory list.

**Task 3 - Constructor Dependency Injection**

Used constructor injection to connect ProductRepository and ShopProperties to ProductService.

**Task 4 - Externalized Configuration**

Used application.properties to store the shop name and currency. Created ShopProperties using @ConfigurationProperties.

**Task 5 - Startup Wiring Report**

Created a CommandLineRunner that displays the shop information and products with prices above PHP 5000.

### Sample Output

```text
================================
         PRODUCT REPORT
================================
Shop: My Web Store
Currency: PHP

Products above PHP 5000:

Laptop - PHP 45000.0
Monitor - PHP 12000.0
Printer - PHP 8500.0
================================
```
