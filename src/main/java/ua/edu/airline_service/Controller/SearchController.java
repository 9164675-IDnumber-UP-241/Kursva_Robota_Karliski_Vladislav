package ua.edu.airline_service.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/search")
@Tag(name = "Глобальний пошук та фільтрація", description = "Операції для кастомної фільтрації сутностей системи")
public class SearchController {

    @GetMapping("/flights")
    @Operation(summary = "Пошук рейсів за параметрами", description = "Пошук розкладу за містами або датами.")
    public ResponseEntity<String> s1() { return ResponseEntity.ok("{\"searchResult\": \"Flights search mock active\"}"); }

    @GetMapping("/passengers")
    @Operation(summary = "Пошук пасажирів", description = "Фільтрація клієнтів за прізвищем або серією паспорта.")
    public ResponseEntity<String> s2() { return ResponseEntity.ok("{\"searchResult\": \"Passengers search mock active\"}"); }

    @GetMapping("/bookings")
    @Operation(summary = "Пошук квитків за кодом", description = "Пошук інформації про бронювання.")
    public ResponseEntity<String> s3() { return ResponseEntity.ok("{\"searchResult\": \"Bookings search mock active\"}"); }
}