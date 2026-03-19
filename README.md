# 🔗 URL Shortener Service

## 📌 Introduction

This project is a URL Shortener Service built using Spring Boot. It converts long URLs into short, easy-to-share links.

## 🚀 Features

* Generate short URL using Base62 encoding
* Redirect to original URL
* Track click count
* REST API support
* Swagger API documentation

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* H2 Database
* Swagger (OpenAPI)

## ⚙️ How It Works

1. User sends long URL
2. System generates unique short code
3. Stores mapping in database
4. Redirects using short URL
5. Tracks clicks

## 📡 API Endpoints

### 🔹 Shorten URL

POST `/shorten?url=YOUR_URL`

### 🔹 Redirect

GET `/{shortCode}`

## 📊 Sample Output

Input:
https://google.com

Output:
http://localhost:8080/aB3

## 🧪 Run Locally

```bash
mvn spring-boot:run
```

Swagger:
http://localhost:8080/swagger-ui.html

## 📁 Project Structure

* controller
* service
* repository
* entity
* util

## 👨‍💻 Author

Farhan Gheri
