# 🏦 Bank API — Spring Boot + ELK Logging

API RESTful para gestionar entidades bancarias con persistencia en H2 y observabilidad integrada mediante **Elasticsearch + Logstash + Kibana (ELK Stack)**.  
Incluye logging estructurado JSON con Logback, y registro de **requests y responses HTTP** mediante **Zalando Logbook**.

---

## 📦 Tecnologías principales

- **Java 21**
- **Spring Boot 3.5.6**
- **Spring Data JPA + H2**
- **Springdoc OpenAPI (Swagger UI)**
- **Lombok**
- **Logbook (Zalando)** → para registrar requests/responses
- **Logback JSON + Logstash TCP Appender**
- **ELK Stack (Elasticsearch, Logstash, Kibana)** vía Docker

---

## ⚙️ Estructura del proyecto

com.bank.demo
├── config/ 
│ ├── Config.java
│ ├── WebClientLoggingConfig.java
│ └── RequestResponseLoggingFilter.java
├── controller/ 
│ └── MainController.java
├── dto/ 
│ ├── RequestBankDTO.java
│ └── ResponseBankDTO.java
├── entities/ 
│ └── Bank.java
├── repository/ 
│ └── BankRepository.java
├── adapters/
│ └── BankRepositoryAdapter.java
├── service/
│ ├── ports/
│ │ ├── BankReadPort.java
│ │ └── BankWritePort.java
│ ├── usecase/ 
│ │ └── BankUseCaseImpl.java
│ └── validators/ 
│ └── DuplicateValidator.java
└── DemoApplication.java 


Swagger disponible en:
➡️ http://localhost:8080/swagger-ui/index.html

Base de datos H2:
➡️ http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:bankdb
Usuario: sa / Contraseña: (vacío)

Levantar el stack ELK
elk/
├── docker-compose.yml
├── logstash/
│   ├── config/logstash.yml
│   └── pipeline/logstash.conf
└── README.md
Ejecutá:

bash

cd elk
docker compose up -d
Esto inicia:

Elasticsearch (http://localhost:9200)

Logstash (puerto TCP 5000)

Kibana (http://localhost:5601)