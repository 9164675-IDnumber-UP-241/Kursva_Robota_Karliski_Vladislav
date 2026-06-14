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
import ua.edu.airline_service.dto.SeatClassCreateRequest;
import ua.edu.airline_service.dto.SeatClassResponse;
import ua.edu.airline_service.dto.SeatClassUpdateRequest;
import ua.edu.airline_service.Service.SeatClassService;

import java.util.List;

@RestController
@RequestMapping("/seat-classes")
@Tag(name = "Управління класами місць", description = "Операції для налаштування рівнів комфорту (Бізнес, Економ) та цінових коефіцієнтів")
public class SeatClassController {

    private final SeatClassService service;

    public SeatClassController(SeatClassService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Отримання всіх налаштованих класів місць", description = "Повертає повний список тарифних конфігурацій комфорту у форматі DTO.")
    @ApiResponse(responseCode = "200", description = "Список конфігурацій успішно завантажено",
            content = @Content(schema = @Schema(implementation = SeatClassResponse.class)))
    public ResponseEntity<List<SeatClassResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримання параметрів класу місця за ID", description = "Повертає опис та назву конкретного класу комфорту через Response DTO.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Клас місця знайдено",
                    content = @Content(schema = @Schema(implementation = SeatClassResponse.class))),
            @ApiResponse(responseCode = "404", description = "Конфігурацію з таким ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<SeatClassResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    @Operation(summary = "Додавання нового класу місць", description = "Створює новий тариф комфорту за допомогою DTO та автоматично розраховує опис.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Клас комфорту успішно додано",
                    content = @Content(schema = @Schema(implementation = SeatClassResponse.class))),
            @ApiResponse(responseCode = "400", description = "Некоректні вхідні дані (помилка валідації)",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<SeatClassResponse> create(@Valid @RequestBody SeatClassCreateRequest request) {
        return new ResponseEntity<>(service.save(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновлення параметрів класу місця", description = "Оновлює дані конфігурації комфорту за її унікальним ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані успішно модифіковано",
                    content = @Content(schema = @Schema(implementation = SeatClassResponse.class))),
            @ApiResponse(responseCode = "400", description = "Некоректні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Клас комфорту не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<SeatClassResponse> update(@PathVariable Long id, @Valid @RequestBody SeatClassUpdateRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалення класу місця за ID", description = "Видаляє налаштування тарифу з системи, якщо немає активних квитків цього типу.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Клас місця успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Спроба видалення несучого класу місця",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
