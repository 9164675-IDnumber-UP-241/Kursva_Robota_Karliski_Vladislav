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
import ua.edu.airline_service.dto.BookingCreateRequest;
import ua.edu.airline_service.dto.BookingResponse;
import ua.edu.airline_service.dto.BookingUpdateRequest;
import ua.edu.airline_service.Service.BookingService;

import java.util.List;

@RestController
@RequestMapping("/bookings")
@Tag(name = "Управління бронюваннями", description = "Операції для оформлення квитків на рейси, перевірки статусів замовлень та їх скасування")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    @Operation(summary = "Отримання списку всіх бронювань", description = "Повертає повний реєстр оформлених бронювань авіакомпанії у форматі DTO.")
    @ApiResponse(responseCode = "200", description = "Реєстр замовлень успішно згенеровано",
            content = @Content(schema = @Schema(implementation = BookingResponse.class)))
    public ResponseEntity<List<BookingResponse>> getAll() {
        return ResponseEntity.ok(bookingService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Пошук бронювання за ID", description = "Повертає деталі конкретного замовлення квитка через Response DTO.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Бронювання успішно знайдено",
                    content = @Content(schema = @Schema(implementation = BookingResponse.class))),
            @ApiResponse(responseCode = "404", description = "Бронювання з таким ID відсутнє в системі",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<BookingResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Створення нового бронювання місця", description = "Оформлює квиток на рейс через контракт DTO. Фіксує поточний час та присвоює статус CONFIRMED.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Бронювання успішно створено та підтверджено",
                    content = @Content(schema = @Schema(implementation = BookingResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідного запиту",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Пасажира або рейс не знайдено в базі даних",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<BookingResponse> create(@Valid @RequestBody BookingCreateRequest request) {
        return new ResponseEntity<>(bookingService.save(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновлення параметрів бронювання", description = "Модифікує існуюче замовлення (зміну місця, рейсу або пасажира) за його ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані бронювання оновлено успішно",
                    content = @Content(schema = @Schema(implementation = BookingResponse.class))),
            @ApiResponse(responseCode = "400", description = "Помилка валідації полів запиту",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Бронювання, рейс або новий пасажир не знайдені",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<BookingResponse> update(@PathVariable Long id, @Valid @RequestBody BookingUpdateRequest request) {
        return ResponseEntity.ok(bookingService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Скасування (видалення) бронювання", description = "Вилучає запис про бронювання із системи за його ідентифікатором.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Бронювання успішно скасовано"),
            @ApiResponse(responseCode = "404", description = "Спроба скасування несучого замовлення",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookingService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/passenger/{passengerId}")
    @Operation(summary = "Отримання бронювань пасажира", description = "Повертає список усіх бронювань, оформлених на конкретного пасажира за його ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список бронювань пасажира успішно отримано",
                    content = @Content(schema = @Schema(implementation = BookingResponse.class))),
            @ApiResponse(responseCode = "404", description = "Пасажира з таким ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<List<BookingResponse>> getByPassenger(@PathVariable Long passengerId) {
        return ResponseEntity.ok(bookingService.getByPassengerId(passengerId));
    }
}