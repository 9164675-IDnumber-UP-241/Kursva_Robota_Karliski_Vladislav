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
import ua.edu.airline_service.dto.BookingResponse;
import ua.edu.airline_service.dto.PassengerCreateRequest;
import ua.edu.airline_service.dto.PassengerResponse;
import ua.edu.airline_service.dto.PassengerUpdateRequest;
import ua.edu.airline_service.Service.PassengerService;

import java.util.List;

@RestController
@RequestMapping("/passengers")
@Tag(name = "Управління пасажирами", description = "Операції для реєстрації, пошуку та перегляду профілів пасажирів")
public class PassengerController {

    private final PassengerService passengerService;

    public PassengerController(PassengerService passengerService) {
        this.passengerService = passengerService;
    }

    @PostMapping
    @Operation(summary = "Реєстрація нового пасажира", description = "Створює пасажира в системі за допомогою DTO. Пошта обов'язково має бути унікальною.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Пасажира успішно створено",
                    content = @Content(schema = @Schema(implementation = PassengerResponse.class))),
            @ApiResponse(responseCode = "400", description = "Некоректні вхідні дані (помилка валідації)",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Пасажир з таким email вже існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<PassengerResponse> createPassenger(@Valid @RequestBody PassengerCreateRequest request) {
        return new ResponseEntity<>(passengerService.save(request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Отримання пасажира за ID", description = "Повертає DTO дані про пасажира за його унікальним ідентифікатором.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Пасажира знайдено",
                    content = @Content(schema = @Schema(implementation = PassengerResponse.class))),
            @ApiResponse(responseCode = "404", description = "Пасажира з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<PassengerResponse> getPassengerById(@PathVariable Long id) {
        return ResponseEntity.ok(passengerService.findById(id));
    }

    @GetMapping
    @Operation(summary = "Отримання списку всіх пасажирів", description = "Повертає повний список усіх зареєстрованих пасажирів у форматі Response DTO.")
    @ApiResponse(responseCode = "200", description = "Список успішно отримано",
            content = @Content(schema = @Schema(implementation = PassengerResponse.class)))
    public ResponseEntity<List<PassengerResponse>> getAllPassengers() {
        return ResponseEntity.ok(passengerService.findAll());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновлення даних пасажира", description = "Оновлює дані існуючого пасажира за його ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані пасажира успішно оновлено",
                    content = @Content(schema = @Schema(implementation = PassengerResponse.class))),
            @ApiResponse(responseCode = "400", description = "Некоректні вхідні дані",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Пасажира не знайдено",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<PassengerResponse> updatePassenger(@PathVariable Long id, @Valid @RequestBody PassengerUpdateRequest request) {
        return ResponseEntity.ok(passengerService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Видалення пасажира за ID", description = "Вилучає пасажира з системи. Неможливо видалити пасажира з активними бронюваннями.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Пасажира успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Пасажира з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Конфлікт: у пасажира є активні бронювання",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<Void> deletePassenger(@PathVariable Long id) {
        passengerService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/bookings")
    @Operation(summary = "Отримання бронювань пасажира", description = "Повертає список усіх бронювань, оформлених на конкретного пасажира.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список бронювань успішно отримано",
                    content = @Content(schema = @Schema(implementation = BookingResponse.class))),
            @ApiResponse(responseCode = "404", description = "Пасажира з таким ID не існує",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<List<BookingResponse>> getPassengerBookings(@PathVariable Long id) {
        return ResponseEntity.ok(passengerService.getBookingsByPassengerId(id));
    }
}