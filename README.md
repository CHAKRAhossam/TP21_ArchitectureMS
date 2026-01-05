# TP21 - Client Service with WebClient

## 📋 Description

Microservice for client management using reactive WebClient for inter-service communication. Demonstrates non-blocking HTTP calls in Spring Cloud architecture.

## 🛠️ Technologies

| Technology | Purpose |
|------------|--------|
| Java 17+ | Programming Language |
| Spring Boot 3.x | Application Framework |
| Spring WebFlux | Reactive Web Client |
| Spring Data JPA | Data Persistence |
| Eureka Discovery | Service Registry |

## 📁 Project Structure

```
TP21-Microservices/
├── EurekaServer/              # Discovery server
├── client/                    # Client microservice
│   ├── controllers/
│   │   └── ClientController.java
│   ├── entities/
│   ├── services/
│   └── repositories/
├── service-voiture/           # Vehicle service
│   ├── config/
│   │   └── WebClientConfig.java
│   ├── services/
│   │   └── ClientApi.java    # WebClient calls
│   └── controllers/
└── pom.xml
```

## 🚀 Getting Started

```bash
git clone https://github.com/CHAKRAhossam/TP21_ArchitectureMS.git
cd TP21_ArchitectureMS
mvn spring-boot:run
```

## 👤 Author

**CHAKRA Hossam**

## 📸 Screenshots
<img width="631" height="313" alt="image" src="https://github.com/user-attachments/assets/9245f9be-112c-4639-b684-44a381a10830" />
<img width="631" height="313" alt="image" src="https://github.com/user-attachments/assets/10a4e5a0-e751-4863-9a88-1f6d04fdfddf" />
<img width="631" height="313" alt="image" src="https://github.com/user-attachments/assets/1daeb31b-56f5-48d1-9e80-11c2b2d60ec1" />
<img width="631" height="313" alt="image" src="https://github.com/user-attachments/assets/8d5db0bf-3600-4316-865e-2695fb2e81c3" />
<img width="631" height="313" alt="image" src="https://github.com/user-attachments/assets/01287090-4184-4fd3-80c1-86cd3b04edcb" />
<img width="631" height="313" alt="image" src="https://github.com/user-attachments/assets/99e08bd8-fada-4570-b80b-9ddb5c5dd654" />
