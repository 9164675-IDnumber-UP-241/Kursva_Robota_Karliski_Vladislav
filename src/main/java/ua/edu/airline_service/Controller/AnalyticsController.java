package ua.edu.airline_service.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics")
@Tag(name = "Аналітичні звіти", description = "Агрегаційні дані авіакомпанії")
public class AnalyticsController {

    @GetMapping("/flights/count")
    @Operation(summary = "Загальна кількість рейсів", description = "Агрегує статистику виконаних та запланованих перельотів.")
    public ResponseEntity<String> a1() { return ResponseEntity.ok("{\"totalFlights\": 42}"); }

    @GetMapping("/passengers/count")
    @Operation(summary = "Кількість зареєстрованих клієнтів", description = "Повертає цифру загальної бази пасажирів.")
    public ResponseEntity<String> a2() { return ResponseEntity.ok("{\"totalPassengers\": 156}"); }

    @GetMapping("/bookings/active")
    @Operation(summary = "Активні бронювання", description = "Кількість проданих квитків на майбутні рейси.")
    public ResponseEntity<String> a3() { return ResponseEntity.ok("{\"activeBookings\": 89}"); }

    @GetMapping("/flights/popular")
    @Operation(summary = "Популярні напрямки", description = "Повертає топ-рейси з найбільшим завантаженням.")
    public ResponseEntity<String> a4() { return ResponseEntity.ok("{\"popularRoute\": \"Одеса - Лондон\"}"); }

    @GetMapping("/aircraft/workload")
    @Operation(summary = "Завантаженість літаків", description = "Аналітика частоти використання технічного флоту.")
    public ResponseEntity<String> a5() { return ResponseEntity.ok("{\"workload\": \"Boeing 737-800 - 85%\"}"); }
}