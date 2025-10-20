package com.bank.demo;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@OpenAPIDefinition(
        info = @Info(
                title = "Bank API",
                version = "1.0.0",
                description = """
###  Descripción general

Microservicio **Bank API** desarrollado en **Spring Boot 3.5.6** con arquitectura REST y principios **SOLID**.
Permite gestionar entidades bancarias con operaciones CRUD completas: creación, consulta, actualización y eliminación.

Incluye integración con:
- H2 Database
- Spring Data JPA
- Swagger / OpenAPI
- Zalando Logbook
- ELK Stack (Logstash, Elasticsearch, Kibana)
"""
        )
)
@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
