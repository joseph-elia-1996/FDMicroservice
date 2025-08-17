# README #

# CMS Microservice

## Overview
CMS Microservice is a Spring Boot 3 application built as a WAR project. 
It uses PostgreSQL for persistence and Hibernate for ORM.
The microservice provides APIs for managing accounts, cards, and transactions. 
Unit tests validate the core functionality, and Swagger is used for API documentation.

---

## Prerequisites
- Java 21+
- Maven 3+
- PostgreSQL
- Docker (for deployment)
- Git installed (for version control)

---

## Step 1: Clone the Repository
go to git bash
git clone https://github.com/joseph-elia-1996/CMSMicroservice.git
cd CMSMicroservice


## Step 2: Configure database 
1 - create database and schema using the script in the path (cmsmicroservice\src\main\resources)
2 - update database configuration in application.properties (same path)

## Step 3: Build the Application
mvn clean install

## Step 4: Run the Application
mvn spring-boot:run

## Step 5: Access Swagger API Documentation
http://localhost:8080/CMSMicroservice/swagger-ui/index.html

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
