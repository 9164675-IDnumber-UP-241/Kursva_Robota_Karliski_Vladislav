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
import ua.edu.airline_service.dto.AircraftCreateRequest;
import ua.edu.airline_service.dto.AircraftResponse;
import ua.edu.airline_service.dto.AircraftUpdateRequest;
import ua.edu.airline_service.dto.ApiErrorResponse;
import ua.edu.airline_service.dto.FlightResponse;
import ua.edu.airline_service.Service.AircraftService;

import java.util.List;

@RestController
@RequestMapping("/aircraft")
@Tag(name = "Управління авіафлотом", description = "Операції для реєстрації технічних характеристик літаків, перегляду та видалення суден")
public class AircraftController {

    private final AircraftService aircraftService;

    public AircraftController(AircraftService aircraftService) {
        this.aircraftService = aircraftService;
    }

    @GetMapping
    @Operation(summary = "Отримання списку всього авіафлоту", description = "Повертає перелік усіх зареєстрованих літаків авіакомпанії у форматі DTO.")
    @ApiResponse(responseCode = "200", description = "Реєстр літаків успішно отримано",
            content = @Content(schema = @Schema(implementation = AircraftResponse.class)))
    public ResponseEntity<List<AircraftResponse>> getAll() {
        return ResponseEntity.ok(aircraftService.getAllAircrafts());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Пошук літака за ID", description = "Повертає технічні дані конкретного повітряного судна через Response DTO.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Літак знайдено в базі даних",
                    content = @Content(schema = @Schema(implementation = AircraftResponse.class))),
            @ApiResponse(responseCode = "404", description = "Літак з таким ID відсутній у реєстрі",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<AircraftResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(aircraftService.getAircraftById(id));
    }

    @PostMapping
    @Operation(summary = "Додавання нового літака до флоту", description = "Реєструє нове судно за допомогою DTO. Валідує додатне значення місткості.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Літак успішно додано до системи",
                    content = @Content(schema = @Schema(implementation = AircraftResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних полів",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<AircraftResponse> create(@Valid @RequestBody AircraftCreateRequest request) {
        return new ResponseEntity<>(aircraftService.saveAircraft(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновлення характеристик літака", description = "Змінює параметри існуючого повітряного судна за його унікальним ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані літака успішно оновлено",
                    content = @Content(schema = @Schema(implementation = AircraftResponse.class))),
            @ApiResponse(responseCode = "400", description = "Некоректні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Літак з таким ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<AircraftResponse> update(@PathVariable Long id, @Valid @RequestBody AircraftUpdateRequest request) {
        return ResponseEntity.ok(aircraftService.updateAircraft(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалення літака з реєстру", description = "Вилучає повітряне судно за його ідентифікатором, якщо немає пов'язаних рейсів.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Літак успішно видалено з флоту"),
            @ApiResponse(responseCode = "404", description = "Спроба вилучення несучого літака",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Конфлікт: у літака є активні рейси",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        aircraftService.deleteAircraft(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/flights")
    @Operation(summary = "Отримання рейсів літака", description = "Повертає список усіх рейсів, закріплених за конкретним повітряним судном.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список рейсів літака успішно отримано",
                    content = @Content(schema = @Schema(implementation = FlightResponse.class))),
            @ApiResponse(responseCode = "404", description = "Літак з таким ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<List<FlightResponse>> getFlightsByAircraft(@PathVariable Long id) {
        return ResponseEntity.ok(aircraftService.getFlightsByAircraftId(id));
    }
}