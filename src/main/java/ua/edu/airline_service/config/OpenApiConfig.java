package ua.edu.airline_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Система управління авіаперевезеннями (Airline Service API)")
                        .version("1.0.0")
                        .description("REST API для автоматизації авіаслужби. Система дозволяє керувати пасажирами, рейсами, квитками, бронюваннями та класами місць. Побудована на базі Spring Boot 3, Spring Data JPA та PostgreSQL.")
                        .contact(new Contact()
                                .name("Кафедра інформаційних технологій")
                                .email("student@opnu.edu.ua")));
    }
}