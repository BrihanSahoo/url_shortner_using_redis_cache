# url_shortner_using_redis_cache


# 🔗 URL Shortener with Redis Cache & Rate Limiting

A production-ready **URL Shortener Backend** built using **Spring Boot**, integrated with **MongoDB**, **Redis (Upstash)** for caching, and deployed on **Render**.

---

## 🚀 Features

* 🔗 Shorten long URLs into compact codes
* ⚡ Fast redirection using **Redis caching**
* 🧠 Persistent storage using **MongoDB Atlas**
* 🚫 **Rate limiting** to prevent abuse
* 🌐 Fully deployed backend (cloud-ready)
* 📦 RESTful API for easy integration (React / Flutter / etc.)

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
├── src/
│   ├── controller/      # REST APIs
│   ├── service/         # Business logic
│   ├── repository/      # MongoDB access
│   ├── entity/          # Data models
│   ├── config/          # Redis & Mongo config
│   ├── dto/             # Request objects
│   ├── limit/           # Rate limiter logic
│   └── encoding/        # Short code generator
├── pom.xml
└── README.md
```

---

## 🌐 Live API

```
https://url-shortner-using-redis-cache.onrender.com
```

---

## 📌 API Endpoints

### 1. Shorten URL

```http
POST /url/shorten
```

#### Request Body:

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

### 2. Redirect to Original URL

```http
GET /url/{shortCode}
```

Example:

```
GET /url/abc123
```

➡️ Returns HTTP **302 Redirect** to original URL

---

## ⚡ Redis Caching (Upstash)

### Why Redis?

* Reduce database hits
* Faster response times
* Improve scalability

### How it works:

1. When a short URL is requested:

   * First check Redis cache
   * If found → return instantly ⚡
2. If not found:

   * Fetch from MongoDB
   * Store in Redis
   * Return response

---

## 🚫 Rate Limiting

### Purpose:

Prevent abuse and excessive API usage.

### Implementation:

* Based on user IP address
* Each user has a request limit per time window
* If exceeded:

```http
HTTP 429 - Too Many Requests
```

### Logic:

```java
if (!rateLimiter.allowRequest(user)) {
    return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
}
```

---

## 🗄️ MongoDB Atlas

* Stores mapping of:

  ```
  shortCode → original URL
  ```
* Cloud hosted database
* Persistent storage

---

## ☁️ Deployment (Render)

### Steps:

1. Push project to GitHub
2. Create new Web Service on Render
3. Configure:

#### Root Directory:

```
url_shortner
```

#### Build Command:

```
chmod +x mvnw && ./mvnw clean install
```

#### Start Command:

```
java -jar target/*.jar
```

---

## 🔐 Environment Variables

Set these in Render:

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

## 📱 How to Use from Frontend

### React / Flutter Flow:

1. Call:

   ```
   POST /url/shorten
   ```
2. Get short code
3. Build URL:

   ```
   /url/{shortCode}
   ```
4. Open it → redirect happens automatically

---

## ⚠️ Notes

### 💤 Render Free Tier

* First request may take **30–50 seconds**
* Due to cold start

---

### 🌍 CORS

If calling from frontend:

```java
@CrossOrigin(origins = "*")
```

---

### 🔄 IP Issue (Rate Limiting)

On cloud platforms:

```
getRemoteAddr() may return same IP
```

Better approach:

```java
request.getHeader("X-Forwarded-For")
```

---

## 🧪 Future Improvements

* Custom short URLs
* Analytics (click tracking)
* Expiration support
* Authentication system
* Dashboard UI

---

## 👨‍💻 Author

**Brihan Sahoo**

---

## ⭐ Support

If you like this project:

* ⭐ Star the repo
* 🍴 Fork it
* 🛠️ Build on top of it

---

## 🧠 Summary

This project demonstrates:

* Real-world backend architecture
* Redis caching optimization
* API rate limiting
* Cloud deployment workflow

A solid foundation for scalable systems 🚀
