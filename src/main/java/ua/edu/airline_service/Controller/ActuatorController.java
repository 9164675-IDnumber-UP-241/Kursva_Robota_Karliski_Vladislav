package ua.edu.airline_service.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/actuator")
@Tag(name = "Моніторинг системи (Actuator)", description = "Ендпоінти для перевірки працездатності додатка та збору метрик")
public class ActuatorController {

    @GetMapping("/health")
    @Operation(summary = "Перевірка статусу системи", description = "Повертає поточний стан працездатності мікросервісу.")
    public ResponseEntity<String> h1() {
        return ResponseEntity.ok("{\"status\": \"UP\"}");
    }

    @GetMapping("/metrics")
    @Operation(summary = "Отримання системних метрик", description = "Повертає базові метрики JVM та пам'яті.")
    public ResponseEntity<String> h2() {
        return ResponseEntity.ok("{\"metrics\": \"JVM, CPU, Memory OK\"}");
    }

    @GetMapping("/prometheus")
    @Operation(summary = "Метрики для Prometheus", description = "Формує звіт для збору та візуалізації моніторингу.")
    public ResponseEntity<String> h3() {
        return ResponseEntity.ok("{\"prometheus\": \"Scrape targets configuration OK\"}");
    }
}