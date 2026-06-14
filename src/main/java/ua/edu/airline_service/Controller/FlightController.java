package ua.edu.airline_service.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.airline_service.dto.ApiErrorResponse;
import ua.edu.airline_service.dto.FlightCreateRequest;
import ua.edu.airline_service.dto.FlightResponse;
import ua.edu.airline_service.dto.FlightUpdateRequest;
import ua.edu.airline_service.dto.PassengerResponse;
import ua.edu.airline_service.Service.FlightService;

import java.util.List;

@RestController
@RequestMapping("/flights")
@Tag(name = "Управління рейсами", description = "Операції для планування розкладу, створення, пошуку та видалення авіарейсів")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @GetMapping
    @Operation(summary = "Отримання списку всіх рейсів", description = "Повертає повний перелік запланованих рейсів у форматі DTO.")
    @ApiResponse(responseCode = "200", description = "Список успішно згенеровано",
            content = @Content(schema = @Schema(implementation = FlightResponse.class)))
    public ResponseEntity<List<FlightResponse>> getAll() {
        return ResponseEntity.ok(flightService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Пошук рейсу за ID", description = "Повертає детальну інформацію про один конкретний рейс через Response DTO.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Рейс знайдено",
                    content = @Content(schema = @Schema(implementation = FlightResponse.class))),
            @ApiResponse(responseCode = "404", description = "Рейс із таким ідентифікатором не зареєстрований",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<FlightResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(flightService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Створення нового рейсу", description = "Реєструє новий рейс за допомогою DTO контракту. Перевіряє існування літака.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Рейс успішно створено",
                    content = @Content(schema = @Schema(implementation = FlightResponse.class))),
            @ApiResponse(responseCode = "400", description = "Некоректні вхідні дані (помилка валідації)",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Вказаний літак не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<FlightResponse> create(@Valid @RequestBody FlightCreateRequest request) {
        return new ResponseEntity<>(flightService.save(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновлення даних авіарейсу", description = "Модифікує параметри існуючого рейсу за його ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Рейс успішно оновлено",
                    content = @Content(schema = @Schema(implementation = FlightResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних полів",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Рейс або новий літак не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<FlightResponse> update(@PathVariable Long id, @Valid @RequestBody FlightUpdateRequest request) {
        return ResponseEntity.ok(flightService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалення рейсу за ID", description = "Видаляє рейс із розкладу системи, якщо на нього немає активних бронювань.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Рейс успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Спроба видалення несучого рейсу",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        flightService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/aircraft/{aircraftId}")
    @Operation(summary = "Отримання рейсів літака", description = "Повертає всі рейси, що виконуються конкретним повітряним судном.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список рейсів літака успішно отримано",
                    content = @Content(schema = @Schema(implementation = FlightResponse.class))),
            @ApiResponse(responseCode = "404", description = "Літак з таким ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<List<FlightResponse>> getFlightsByAircraft(@PathVariable Long aircraftId) {
        return ResponseEntity.ok(flightService.getFlightsByAircraftId(aircraftId));
    }

    @GetMapping("/{id}/passengers")
    @Operation(summary = "Отримання пасажирів рейсу", description = "Повертає список пасажирів, що мають бронювання на конкретний рейс.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список пасажирів рейсу успішно отримано",
                    content = @Content(schema = @Schema(implementation = PassengerResponse.class))),
            @ApiResponse(responseCode = "404", description = "Рейс з таким ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<List<PassengerResponse>> getPassengersByFlight(@PathVariable Long id) {
        return ResponseEntity.ok(flightService.getPassengersByFlightId(id));
    }
}