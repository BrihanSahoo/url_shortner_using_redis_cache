# 🔗 URL Shortener with Redis Cache & Rate Limiting

A production-ready **URL Shortener Backend** built using **Spring Boot**, integrated with **MongoDB Atlas**, **Upstash Redis (serverless caching)**, and deployed on **Render**.

---

## 🌐 Live API

👉 https://url-shortner-using-redis-cache.onrender.com

---

## 🚀 Features

* 🔗 Convert long URLs into short, shareable links
* ⚡ Ultra-fast redirection using **Redis caching**
* 🧠 Persistent storage with **MongoDB Atlas**
* 🚫 Built-in **Rate Limiting** to prevent abuse
* ☁️ Fully deployed backend (cloud-native)
* 📦 REST API ready for **React / Flutter / Mobile apps**

---

## 🧱 Tech Stack

| Layer      | Technology    |
| ---------- | ------------- |
| Backend    | Spring Boot   |
| Database   | MongoDB Atlas |
| Cache      | Upstash Redis |
| Deployment | Render        |
| Language   | Java          |

---

## 📂 Project Structure

```
url_shortner/
├── src/main/java/com/example/url_shortner/
│   ├── controller/      # REST APIs
│   ├── service/         # Business logic
│   ├── repository/      # MongoDB interaction
│   ├── entity/          # Data models
│   ├── config/          # Redis & Mongo configs
│   ├── dto/             # Request DTOs
│   ├── limit/           # Rate limiter
│   └── encoding/        # Short code generator
├── src/main/resources/
│   └── application.properties
├── pom.xml
└── README.md
```

---

## 📌 API Endpoints

### 🔹 1. Shorten URL

```http
POST /url/shorten
```

#### Request:

```json
{
  "url": "https://example.com"
}
```

#### Response:

```
abc123
```

---

### 🔹 2. Redirect

```http
GET /url/{shortCode}
```

Example:

```
GET /url/abc123
```

➡️ Returns **HTTP 302 Redirect** to the original URL

---

## ⚡ Redis Caching (Upstash)

### Why Redis?

* Reduce database load
* Improve response time
* Enable scalability

### Flow:

1. Request comes with `shortCode`
2. Check Redis:

   * ✅ Found → return instantly
   * ❌ Not found → fetch from MongoDB
3. Store result in Redis
4. Return response

---

## 🚫 Rate Limiting

### Purpose:

Protect API from abuse and excessive traffic.

### Implementation:

* Based on user IP
* Limits number of requests per time window

### If exceeded:

```http
HTTP 429 - Too Many Requests
```

### Code Logic:

```java
if (!rateLimiter.allowRequest(user)) {
    return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
}
```

---

## 🗄️ MongoDB Atlas

Stores mapping:

```
shortCode → original URL
```

* Cloud-hosted
* Persistent
* Highly available

---

## ☁️ Deployment (Render)

### Configuration

| Setting        | Value                                   |
| -------------- | --------------------------------------- |
| Root Directory | `url_shortner`                          |
| Build Command  | `chmod +x mvnw && ./mvnw clean install` |
| Start Command  | `java -jar target/*.jar`                |

---

## 🔐 Environment Variables

Configure in Render:

```
SPRING_DATA_MONGODB_URI=your_mongodb_uri
SPRING_DATA_REDIS_URL=your_upstash_redis_url
PORT=8080
```

---

## ⚙️ application.properties

```properties
spring.application.name=url_shortner

spring.data.mongodb.uri=${SPRING_DATA_MONGODB_URI}
spring.data.redis.url=${SPRING_DATA_REDIS_URL}

server.port=${PORT:8080}
```

---

## 📱 Frontend Integration

### Flow:

1. Call:

```
POST /url/shorten
```

2. Receive:

```
shortCode
```

3. Construct:

```
https://url-shortner-using-redis-cache.onrender.com/url/{shortCode}
```

4. Open → automatic redirect

---

## ⚠️ Important Notes

### 💤 Cold Start (Render Free Tier)

* First request may take **30–50 seconds**
* Service sleeps when inactive

---

### 🌍 CORS (Required for Frontend)

```java
@CrossOrigin(origins = "*")
```

---

### 🔄 Rate Limiting IP Fix

Instead of:

```java
request.getRemoteAddr()
```

Use:

```java
request.getHeader("X-Forwarded-For")
```

---

## 🧪 Future Improvements

* Custom aliases (custom short URLs)
* Click analytics dashboard
* Expiry links
* User authentication
* Admin panel

---

## 👨‍💻 Author

**Brihan Sahoo**

---

## ⭐ Support

If you found this useful:

* ⭐ Star the repo
* 🍴 Fork it
* 🚀 Build on top of it

---

## 🧠 Summary

This project demonstrates:

* Scalable backend design
* Redis caching strategy
* Rate limiting implementation
* Cloud deployment pipeline

A strong real-world backend system 🚀
