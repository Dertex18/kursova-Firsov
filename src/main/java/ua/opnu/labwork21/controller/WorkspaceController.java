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
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.opnu.labwork21.service.WorkspaceService;

import java.util.List;

@Tag(
        name = "Управління робочими місцями",
        description = "Операції для створення, перегляду, оновлення та видалення робочих місць у будівлях коворкінгу. " +
                "Робоче місце може мати кілька типів (наприклад, 'hot-desk' та 'з вікном' одночасно). " +
                "Кожне місце прив'язане до конкретної будівлі."
)
@RestController
@RequestMapping("/workspaces")
public class WorkspaceController {

    private final WorkspaceService workspaceService;

    public WorkspaceController(WorkspaceService workspaceService) {
        this.workspaceService = workspaceService;
    }

    @Operation(
            summary = "Створити робоче місце",
            description = "Реєструє нове робоче місце у вказаній будівлі. " +
                    "Обов'язково вказати: назву (від 2 до 100 символів), поверх (1–200), " +
                    "місткість (1–1000 осіб) та ID будівлі, до якої належить місце."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Робоче місце успішно створено",
                    content = @Content(schema = @Schema(implementation = WorkspaceResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації: порожня назва, некоректний номер поверху або місткість поза допустимими межами",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Будівлю з вказаним buildingId не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping
    public ResponseEntity<WorkspaceResponseDto> createWorkspace(@Valid @RequestBody WorkspaceRequestDto dto) {
        return ResponseEntity.ok(workspaceService.save(dto));
    }

    @Operation(
            summary = "Отримати всі робочі місця",
            description = "Повертає список усіх робочих місць у системі з інформацією про будівлю та типи."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список робочих місць успішно отримано (може бути порожнім)",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = WorkspaceResponseDto.class)))
            )
    })
    @GetMapping
    public ResponseEntity<List<WorkspaceResponseDto>> getAllWorkspaces() {
        return ResponseEntity.ok(workspaceService.findAll());
    }

    @Operation(
            summary = "Отримати робоче місце за ID",
            description = "Повертає детальну інформацію про конкретне робоче місце: поверх, місткість, будівлю та прив'язані типи."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Робоче місце знайдено та повернуто",
                    content = @Content(schema = @Schema(implementation = WorkspaceResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Неправильний тип параметра ID (не число)",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Робоче місце з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<WorkspaceResponseDto> getWorkspaceById(
            @Parameter(description = "Ідентифікатор робочого місця", example = "1", required = true)
            @PathVariable Long id) {
        return ResponseEntity.ok(workspaceService.findById(id));
    }

    @Operation(
            summary = "Оновити робоче місце",
            description = "Оновлює дані існуючого робочого місця. " +
                    "Повне оновлення — всі поля замінюються новими значеннями. " +
                    "При зміні buildingId перевіряється існування нової будівлі."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Робоче місце успішно оновлено",
                    content = @Content(schema = @Schema(implementation = WorkspaceResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Робоче місце або будівлю з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<WorkspaceResponseDto> updateWorkspace(
            @Parameter(description = "Ідентифікатор робочого місця", example = "1", required = true)
            @PathVariable Long id,
            @Valid @RequestBody WorkspaceRequestDto dto) {
        return ResponseEntity.ok(workspaceService.update(id, dto));
    }

    @Operation(
            summary = "Видалити робоче місце",
            description = "Видаляє робоче місце з системи. " +
                    "Якщо на це місце є активні бронювання, видалення може бути заборонено."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Робоче місце успішно видалено, тіло відповіді відсутнє"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Робоче місце з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkspace(
            @Parameter(description = "Ідентифікатор робочого місця", example = "1", required = true)
            @PathVariable Long id) {
        workspaceService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Отримати робочі місця за будівлею",
            description = "Повертає список усіх робочих місць, що належать до вказаної будівлі."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список робочих місць будівлі успішно отримано (може бути порожнім)",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = WorkspaceResponseDto.class)))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Будівлю з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/building/{buildingId}")
    public ResponseEntity<List<WorkspaceResponseDto>> getWorkspacesByBuilding(
            @Parameter(description = "Ідентифікатор будівлі", example = "1", required = true)
            @PathVariable Long buildingId) {
        return ResponseEntity.ok(workspaceService.findByBuilding(buildingId));
    }

    @Operation(
            summary = "Додати тип до робочого місця",
            description = "Прив'язує існуючий тип (WorkspaceType) до вказаного робочого місця. " +
                    "Якщо тип вже прив'язаний, повторна операція ігнорується або повертає помилку."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Тип успішно додано до робочого місця",
                    content = @Content(schema = @Schema(implementation = WorkspaceResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Робоче місце або тип з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Вказаний тип вже прив'язаний до цього робочого місця",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping("/{id}/types/{typeId}")
    public ResponseEntity<WorkspaceResponseDto> addTypeToWorkspace(
            @Parameter(description = "Ідентифікатор робочого місця", example = "1", required = true)
            @PathVariable Long id,
            @Parameter(description = "Ідентифікатор типу робочого місця", example = "2", required = true)
            @PathVariable Long typeId) {
        return ResponseEntity.ok(workspaceService.addType(id, typeId));
    }

    @Operation(
            summary = "Видалити тип з робочого місця",
            description = "Відв'язує тип від вказаного робочого місця. " +
                    "Сам тип не видаляється з системи, лише знімається прив'язка."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Тип успішно відв'язано від робочого місця, тіло відповіді відсутнє"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Робоче місце або тип з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("/{id}/types/{typeId}")
    public ResponseEntity<Void> removeTypeFromWorkspace(
            @Parameter(description = "Ідентифікатор робочого місця", example = "1", required = true)
            @PathVariable Long id,
            @Parameter(description = "Ідентифікатор типу робочого місця", example = "2", required = true)
            @PathVariable Long typeId) {
        workspaceService.removeType(id, typeId);
        return ResponseEntity.noContent().build();
    }
}
