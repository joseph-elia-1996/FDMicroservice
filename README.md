# README #

# Fraud Detection Microservice

## Overview
FD Microservice is a Spring Boot 3 application built as a WAR project. 
It uses PostgreSQL for persistence and Hibernate for ORM.
The microservice provides API for **performing fraud checks transactions**. 
It is integrated with CMS Microservice using **Spring Cloud OpenFeign** for declarative REST clients.
Unit tests validate the core functionality, and Swagger is used for API documentation.

---

## Prerequisites
- Java 21+
- Maven 3+
- PostgreSQL
- Docker (for deployment)
- Git (for version control)

---

## Step 1: Clone the Repository
go to git bash
git clone https://github.com/joseph-elia-1996/FDMicroservice.git
cd FDMicroservice


## Step 2: Configure database
update database configuration in application.properties ((fdmicroservice\src\main\resources)

## Step 3: Build the Application
mvn clean install

## Step 4: Run the Application
mvn spring-boot:run

## Step 5: Access Swagger API Documentation
http://localhost:8081/FDMicroservice/swagger-ui/index.html

## Step 6: Run Unit Tests
mvn test

## Step 7: Dockerize the Application
1 - use docker or docker-compose 
2 - build image

## Step 8: Commit Changes to GitHub
1 - git status
2 - git add .
3 - git commit -m "Initial commit"
4 - git push origin main
