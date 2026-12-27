# Student Management System

Microservices project built with Spring Boot, Eureka, Spring Cloud Gateway and Zipkin.

| Part | Port |
|------|------|
| zipkin-server | 9411 |
| eureka-server | 8761 |
| student-service | 8081 |
| course-service | 8082 |
| api-gateway | 8080 |

## Run

Java 17 or newer is required. Start each part in its own terminal, in this order.

1. **Zipkin** (official server, not our code). Download it once into `zipkin-server`:
   https://repo1.maven.org/maven2/io/zipkin/zipkin-server/3.6.1/zipkin-server-3.6.1-exec.jar

   ```
   cd zipkin-server
   java -jar zipkin-server-3.6.1-exec.jar
   ```

2. **Eureka**, then **student-service**, **course-service** and **api-gateway**.
   Run them from NetBeans, or run this in each folder:

   ```
   mvn spring-boot:run
   ```

Wait about a minute after starting, so the services can register and find each other.
Until then the gateway may answer 503.

## Test

- Eureka: http://localhost:8761
- Through the gateway: http://localhost:8080/api/students/101/details
- Zipkin: http://localhost:9411, then press **Run Query**
- Postman: import `StudentManagementSystem.postman_collection.json` and run it.
  Run the whole collection from top to bottom, because Zipkin needs requests to show.
