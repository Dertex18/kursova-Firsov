package main.java.ua.opnu.labwork21.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import ua.opnu.labwork21.dto.*;
import ua.opnu.labwork21.exception.ErrorResponse;
import ua.opnu.labwork21.service.ReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Управління бронюваннями",
        description = "Операції для створення, перегляду, оновлення та скасування бронювань робочих місць. " +
                "Бронювання прив'язує користувача до конкретного робочого місця на визначений проміжок часу. " +
                "Час завершення бронювання повинен бути у майбутньому."
)
@RestController
@RequestMapping("/reservations")
public class ReservationController {

    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @Operation(
            summary = "Створити бронювання",
            description = "Реєструє нове бронювання робочого місця для конкретного користувача. " +
                    "Перевіряється: існування користувача та робочого місця за вказаними ID, " +
                    "час завершення повинен бути в майбутньому, " +
                    "час завершення повинен бути пізніше часу початку. " +
                    "Перетин часових інтервалів з наявними бронюваннями може бути заборонено."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Бронювання успішно створено",
                    content = @Content(schema = @Schema(implementation = ReservationResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації: обов'язкові поля відсутні, час завершення у минулому або некоректні дані",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Користувача або робоче місце з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Робоче місце вже заброньоване на вказаний час",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping
    public ResponseEntity<ReservationResponseDto> createReservation(@Valid @RequestBody ReservationRequestDto dto) {
        return ResponseEntity.ok(reservationService.save(dto));
    }

    @Operation(
            summary = "Отримати всі бронювання",
            description = "Повертає повний список усіх бронювань у системі, включаючи минулі та скасовані."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список бронювань успішно отримано (може бути порожнім)",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = ReservationResponseDto.class)))
            )
    })
    @GetMapping
    public ResponseEntity<List<ReservationResponseDto>> getAllReservations() {
        return ResponseEntity.ok(reservationService.findAll());
    }

    @Operation(
            summary = "Отримати бронювання за ID",
            description = "Повертає детальну інформацію про конкретне бронювання: дати, статус, дані користувача та робочого місця."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Бронювання знайдено та повернуто",
                    content = @Content(schema = @Schema(implementation = ReservationResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Неправильний тип параметра ID (не число)",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Бронювання з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ReservationResponseDto> getReservationById(
            @Parameter(description = "Ідентифікатор бронювання", example = "1", required = true)
            @PathVariable Long id) {
        return ResponseEntity.ok(reservationService.findById(id));
    }

    @Operation(
            summary = "Оновити бронювання",
            description = "Оновлює дані існуючого бронювання (час, статус, користувача або робоче місце). " +
                    "Повне оновлення — всі поля замінюються новими значеннями. " +
                    "Діють ті самі правила валідації, що й при створенні."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Бронювання успішно оновлено",
                    content = @Content(schema = @Schema(implementation = ReservationResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Бронювання, користувача або робоче місце з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<ReservationResponseDto> updateReservation(
            @Parameter(description = "Ідентифікатор бронювання", example = "1", required = true)
            @PathVariable Long id,
            @Valid @RequestBody ReservationRequestDto dto) {
        return ResponseEntity.ok(reservationService.update(id, dto));
    }

    @Operation(
            summary = "Скасувати бронювання",
            description = "Видаляє бронювання з системи за його ідентифікатором. " +
                    "Операція незворотна — запис повністю видаляється з бази даних."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Бронювання успішно скасовано, тіло відповіді відсутнє"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Бронювання з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelReservation(
            @Parameter(description = "Ідентифікатор бронювання", example = "1", required = true)
            @PathVariable Long id) {
        reservationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Отримати активні бронювання",
            description = "Повертає список лише активних бронювань (зі статусом ACTIVE або CONFIRMED), " +
                    "час завершення яких ще не настав."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список активних бронювань успішно отримано (може бути порожнім)",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = ReservationResponseDto.class)))
            )
    })
    @GetMapping("/active")
    public ResponseEntity<List<ReservationResponseDto>> getActiveReservations() {
        return ResponseEntity.ok(reservationService.findActive());
    }
}
