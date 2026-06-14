package main.java.ua.opnu.labwork21.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import ua.opnu.labwork21.entity.ReservationStatus;

import java.time.LocalDateTime;

@Schema(description = "Дані для створення або оновлення бронювання")
public class ReservationRequestDto {

    @Schema(
            description = "Час початку бронювання у форматі ISO 8601",
            example = "2026-07-01T09:00:00",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Час початку не може бути порожнім")
    private LocalDateTime startTime;

    @Schema(
            description = "Час завершення бронювання. Повинен бути в майбутньому та пізніше startTime",
            example = "2026-07-01T18:00:00",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Час завершення не може бути порожнім")
    @Future(message = "Час завершення повинен бути в майбутньому")
    private LocalDateTime endTime;

    @Schema(
            description = "Статус бронювання: ACTIVE — активне, CANCELLED — скасоване, COMPLETED — завершене",
            example = "ACTIVE",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "Статус не може бути порожнім")
    private ReservationStatus status;

    @Schema(
            description = "Ідентифікатор користувача, який бронює місце",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "ID користувача не може бути порожнім")
    private Long userId;

    @Schema(
            description = "Ідентифікатор робочого місця, яке бронюється",
            example = "5",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotNull(message = "ID робочого місця не може бути порожнім")
    private Long workspaceId;

    public ReservationRequestDto() {}
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public Long getWorkspaceId() { return workspaceId; }
    public void setWorkspaceId(Long workspaceId) { this.workspaceId = workspaceId; }
}
