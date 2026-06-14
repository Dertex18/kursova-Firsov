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
import ua.opnu.labwork21.service.WorkspaceTypeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Управління типами робочих місць",
        description = "Операції для створення, перегляду та видалення типів робочих місць. " +
                "Типи є довідниковими даними (наприклад: 'hot-desk', 'приватний офіс', 'конференц-зал'). " +
                "Один тип може бути прив'язаний до кількох робочих місць."
)
@RestController
@RequestMapping("/workspace-types")
public class WorkspaceTypeController {

    private final WorkspaceTypeService workspaceTypeService;

    public WorkspaceTypeController(WorkspaceTypeService workspaceTypeService) {
        this.workspaceTypeService = workspaceTypeService;
    }

    @Operation(
            summary = "Створити тип робочого місця",
            description = "Додає новий тип до довідника типів робочих місць. " +
                    "Назва типу є обов'язковою та унікальною (від 2 до 50 символів). " +
                    "Опис є необов'язковим (до 500 символів)."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Тип робочого місця успішно створено",
                    content = @Content(schema = @Schema(implementation = WorkspaceTypeResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Помилка валідації: порожня назва або перевищено максимальну довжину опису",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Тип з такою назвою вже існує",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping
    public ResponseEntity<WorkspaceTypeResponseDto> createWorkspaceType(@Valid @RequestBody WorkspaceTypeRequestDto dto) {
        return ResponseEntity.ok(workspaceTypeService.save(dto));
    }

    @Operation(
            summary = "Отримати всі типи робочих місць",
            description = "Повертає повний список типів робочих місць із довідника."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список типів успішно отримано (може бути порожнім)",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = WorkspaceTypeResponseDto.class)))
            )
    })
    @GetMapping
    public ResponseEntity<List<WorkspaceTypeResponseDto>> getAllWorkspaceTypes() {
        return ResponseEntity.ok(workspaceTypeService.findAll());
    }

    @Operation(
            summary = "Отримати тип робочого місця за ID",
            description = "Повертає інформацію про конкретний тип робочого місця за його ідентифікатором."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Тип знайдено та повернуто",
                    content = @Content(schema = @Schema(implementation = WorkspaceTypeResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Неправильний тип параметра ID (не число)",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Тип з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<WorkspaceTypeResponseDto> getWorkspaceTypeById(
            @Parameter(description = "Ідентифікатор типу робочого місця", example = "1", required = true)
            @PathVariable Long id) {
        return ResponseEntity.ok(workspaceTypeService.findById(id));
    }

    @Operation(
            summary = "Видалити тип робочого місця",
            description = "Видаляє тип із довідника. " +
                    "Якщо тип прив'язаний до робочих місць, видалення може бути заборонено або призведе до від'єднання прив'язок."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "204",
                    description = "Тип успішно видалено, тіло відповіді відсутнє"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Тип з вказаним ID не знайдено",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkspaceType(
            @Parameter(description = "Ідентифікатор типу робочого місця", example = "1", required = true)
            @PathVariable Long id) {
        workspaceTypeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
