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
import ua.opnu.labwork21.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Управління користувачами",
        description = "Операції для реєстрації, перегляду, оновлення та видалення профілів користувачів коворкінгу. " +
                "Email є унікальним ідентифікатором кожного користувача в системі."
)
@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(
            summary = "Зареєструвати користувача",
            description = "Створює новий профіль користувача. " +
                    "Email повинен бути унікальним та відповідати стандартному формату (user@domain.com). " +
                    "Поля firstName, lastName та email є обов'язковими. " +
                    "Номер телефону необов'язковий, але повинен відповідати формату: від 7 до 15 цифр, допускається символ '+' на початку."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Користувача успішно зареєстровано",
                    content = @Content(schema = @Schema(implementation = UserResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації: невірний формат email, порожні обов'язкові поля або невірний формат телефону",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Користувач з таким email вже зареєстрований",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto dto) {
        return ResponseEntity.ok(userService.save(dto));
    }

    @Operation(
            summary = "Отримати всіх користувачів",
            description = "Повертає список усіх зареєстрованих користувачів системи."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список користувачів успішно отримано (може бути порожнім)",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = UserResponseDto.class)))
            )
    })
    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        return ResponseEntity.ok(userService.findAll());
    }

    @Operation(
            summary = "Отримати користувача за ID",
            description = "Повертає профіль конкретного користувача за його ідентифікатором."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Користувача знайдено та повернуто",
                    content = @Content(schema = @Schema(implementation = UserResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Неправильний тип параметра ID (не число)",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Користувача з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUserById(
            @Parameter(description = "Ідентифікатор користувача", example = "1", required = true)
            @PathVariable Long id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    @Operation(
            summary = "Оновити профіль користувача",
            description = "Оновлює дані існуючого профілю користувача. " +
                    "При зміні email перевіряється унікальність нового значення. " +
                    "Повне оновлення — всі поля замінюються."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Профіль користувача успішно оновлено",
                    content = @Content(schema = @Schema(implementation = UserResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Користувача з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Email вже використовується іншим користувачем",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(
            @Parameter(description = "Ідентифікатор користувача", example = "1", required = true)
            @PathVariable Long id,
            @Valid @RequestBody UserRequestDto dto) {
        return ResponseEntity.ok(userService.update(id, dto));
    }

    @Operation(
            summary = "Видалити користувача",
            description = "Видаляє профіль користувача з системи. " +
                    "Якщо у користувача є активні бронювання, видалення може бути заборонено."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Користувача успішно видалено, тіло відповіді відсутнє"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Користувача з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @Parameter(description = "Ідентифікатор користувача", example = "1", required = true)
            @PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Отримати бронювання користувача",
            description = "Повертає список усіх бронювань, що належать конкретному користувачу, " +
                    "включаючи минулі та скасовані."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список бронювань користувача успішно отримано (може бути порожнім)",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = ReservationResponseDto.class)))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Користувача з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/{id}/reservations")
    public ResponseEntity<List<ReservationResponseDto>> getUserReservations(
            @Parameter(description = "Ідентифікатор користувача", example = "1", required = true)
            @PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserReservations(id));
    }
}
