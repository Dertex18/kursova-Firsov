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
import ua.opnu.labwork21.service.BuildingService;

import java.util.List;

@Tag(
        name = "Управління будівлями",
        description = "Операції для створення, перегляду, оновлення та видалення будівель коворкінгу. " +
                "Будівля є основною структурною одиницею — вона містить робочі місця та прив'язана до конкретного міста й адреси."
)
@RestController
@RequestMapping("/buildings")
public class BuildingController {

    private final BuildingService buildingService;

    public BuildingController(BuildingService buildingService) {
        this.buildingService = buildingService;
    }

    @Operation(
            summary = "Створити будівлю",
            description = "Реєструє нову будівлю в системі. Назва будівлі має бути унікальною в межах одного міста. " +
                    "Поля name, city та address є обов'язковими."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Будівлю успішно створено",
                    content = @Content(schema = @Schema(implementation = BuildingResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації вхідних даних (порожні поля або порушення обмежень довжини)",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Будівля з такою назвою та адресою вже існує",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping
    public ResponseEntity<BuildingResponseDto> createBuilding(@Valid @RequestBody BuildingRequestDto dto) {
        return ResponseEntity.ok(buildingService.save(dto));
    }

    @Operation(
            summary = "Отримати всі будівлі",
            description = "Повертає список усіх будівель, зареєстрованих у системі, з кількістю робочих місць у кожній."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список будівель успішно отримано (може бути порожнім)",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = BuildingResponseDto.class)))
            )
    })
    @GetMapping
    public ResponseEntity<List<BuildingResponseDto>> getAllBuildings() {
        return ResponseEntity.ok(buildingService.findAll());
    }

    @Operation(
            summary = "Отримати будівлю за ID",
            description = "Повертає детальну інформацію про конкретну будівлю за її ідентифікатором."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Будівлю знайдено та повернуто",
                    content = @Content(schema = @Schema(implementation = BuildingResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Неправильний тип параметра ID (не число)",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Будівлю з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<BuildingResponseDto> getBuildingById(
            @Parameter(description = "Ідентифікатор будівлі", example = "1", required = true)
            @PathVariable Long id) {
        return ResponseEntity.ok(buildingService.findById(id));
    }

    @Operation(
            summary = "Оновити будівлю",
            description = "Оновлює дані існуючої будівлі за її ідентифікатором. " +
                    "Усі поля замінюються новими значеннями (повне оновлення). " +
                    "Перевіряється унікальність назви у місті."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Будівлю успішно оновлено",
                    content = @Content(schema = @Schema(implementation = BuildingResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації вхідних даних",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Будівлю з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<BuildingResponseDto> updateBuilding(
            @Parameter(description = "Ідентифікатор будівлі", example = "1", required = true)
            @PathVariable Long id,
            @Valid @RequestBody BuildingRequestDto dto) {
        return ResponseEntity.ok(buildingService.update(id, dto));
    }

    @Operation(
            summary = "Видалити будівлю",
            description = "Видаляє будівлю з системи за її ідентифікатором. " +
                    "Якщо будівля містить робочі місця, видалення може бути заборонено."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Будівлю успішно видалено, тіло відповіді відсутнє"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Будівлю з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBuilding(
            @Parameter(description = "Ідентифікатор будівлі", example = "1", required = true)
            @PathVariable Long id) {
        buildingService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Отримати робочі місця будівлі",
            description = "Повертає список усіх робочих місць, що належать до вказаної будівлі, " +
                    "з інформацією про поверх, місткість та типи."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список робочих місць успішно отримано (може бути порожнім)",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = WorkspaceResponseDto.class)))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Будівлю з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/{id}/workspaces")
    public ResponseEntity<List<WorkspaceResponseDto>> getBuildingWorkspaces(
            @Parameter(description = "Ідентифікатор будівлі", example = "1", required = true)
            @PathVariable Long id) {
        return ResponseEntity.ok(buildingService.getWorkspaces(id));
    }
}
