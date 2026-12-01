# Spring Boot + Vaadin Flow integration example using Spring JDBC Template

[![Java CI with Maven](https://github.com/hendisantika/spring-boot-vaadin/actions/workflows/maven.yml/badge.svg)](https://github.com/hendisantika/spring-boot-vaadin/actions/workflows/maven.yml)
![Java](https://img.shields.io/badge/Java-25-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-6DB33F?logo=springboot)
![Vaadin](https://img.shields.io/badge/Vaadin-25.3.7-00B4F0?logo=vaadin)

This example shows how to build a web UI on top of a relational database using plain Java:
[Vaadin Flow](https://vaadin.com/flow) for the UI and Spring's `JdbcTemplate` for data access.
By default it runs on an in-memory **H2** database that is seeded from `schema.sql`.

## Tech Stack

| Component    | Version             |
|--------------|---------------------|
| Java (JDK)   | 25                  |
| Spring Boot  | 4.2.0               |
| Vaadin Flow  | 25.3.7              |
| H2 Database  | 2.5.252             |
| Maven        | 3.9.11 (via wrapper)|
| Tests        | JUnit 5 + AssertJ   |

## Features

- Grid listing all customers (first name, last name)
- Select a row to edit the customer in a form bound with Vaadin `Binder`
- Save changes back to the database through `JdbcTemplate`

## Project Structure

```
src/main/java/com/example
├── DemoApplication.java   # Spring Boot entry point
├── Customer.java          # Customer model
├── CustomerService.java   # JdbcTemplate-based data access
└── VaadinUI.java          # Vaadin Flow view (@Route "")
src/main/resources
├── application.properties
└── schema.sql             # Table + seed data
```

## Prerequisites

- JDK 25
- (Optional) Maven 3.9+ — or simply use the bundled Maven Wrapper `./mvnw`

## Getting Started

Run the application:

```shell
./mvnw clean spring-boot:run
```

Then open [http://localhost:8080](http://localhost:8080).

Build & run the tests:

```shell
./mvnw clean verify
```

## Using MySQL instead of H2

Add the MySQL driver to `pom.xml`:

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```

and configure `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost/demo
spring.datasource.username=root
spring.datasource.password=root
spring.sql.init.mode=always
```

## CI/CD & Dependency Updates

- **GitHub Actions** — [`.github/workflows/maven.yml`](.github/workflows/maven.yml) builds and tests the project with JDK 25
  (Temurin) on every push / pull request to `master`, and submits the Maven dependency graph to GitHub.
- **Dependabot** — [`.github/dependabot.yml`](.github/dependabot.yml) keeps Maven dependencies (daily) and GitHub
  Actions (weekly) up to date, grouping Spring and Vaadin updates and skipping major version bumps that need a manual
  migration.

## Screenshot

Home Page

![Home Page](img/home.png "Home Page")
