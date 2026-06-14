package main.java.ua.opnu.labwork21.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Дані для створення або оновлення робочого місця")
public class WorkspaceRequestDto {

    @Schema(
            description = "Назва робочого місця. Повинна бути унікальною в межах будівлі",
            example = "Переговорна кімната A",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Назва робочого місця не може бути порожньою")
    @Size(min = 2, max = 100, message = "Назва повинна містити від 2 до 100 символів")
    private String name;

    @Schema(
            description = "Номер поверху, на якому розташоване робоче місце (від 1 до 200)",
            example = "3",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Поверх не може бути порожнім")
    @Min(value = 1, message = "Номер поверху повинен бути не менше 1")
    @Max(value = 200, message = "Номер поверху не може перевищувати 200")
    private Integer floor;

    @Schema(
            description = "Максимальна кількість осіб, що можуть одночасно перебувати на місці (від 1 до 1000)",
            example = "10",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Місткість не може бути порожньою")
    @Min(value = 1, message = "Місткість повинна бути не менше 1")
    @Max(value = 1000, message = "Місткість не може перевищувати 1000")
    private Integer capacity;

    @Schema(
            description = "Ідентифікатор будівлі, до якої належить це робоче місце",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "ID будівлі не може бути порожнім")
    private Long buildingId;

    public WorkspaceRequestDto() {}
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getFloor() { return floor; }
    public void setFloor(Integer floor) { this.floor = floor; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public Long getBuildingId() { return buildingId; }
    public void setBuildingId(Long buildingId) { this.buildingId = buildingId; }
}
