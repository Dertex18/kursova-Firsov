package main.java.ua.opnu.labwork21.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import ua.opnu.labwork21.entity.ReservationStatus;

import java.time.LocalDateTime;

@Schema(description = "Дані бронювання, що повертаються сервером")
public class ReservationResponseDto {

    @Schema(description = "Унікальний ідентифікатор бронювання", example = "1")
    private Long id;

    @Schema(description = "Час початку бронювання", example = "2026-07-01T09:00:00")
    private LocalDateTime startTime;

    @Schema(description = "Час завершення бронювання", example = "2026-07-01T18:00:00")
    private LocalDateTime endTime;

    @Schema(description = "Поточний статус бронювання", example = "ACTIVE")
    private ReservationStatus status;

    @Schema(description = "Ідентифікатор користувача, який зробив бронювання", example = "1")
    private Long userId;

    @Schema(description = "Повне ім'я користувача (ім'я + прізвище)", example = "Іван Петренко")
    private String userFullName;

    @Schema(description = "Ідентифікатор забронованого робочого місця", example = "5")
    private Long workspaceId;

    @Schema(description = "Назва забронованого робочого місця", example = "Переговорна кімната A")
    private String workspaceName;

    @Schema(description = "Назва будівлі, де знаходиться робоче місце", example = "Techno Hub Центр")
    private String buildingName;

    public ReservationResponseDto() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public ReservationStatus getStatus() { return status; }
    public void setStatus(ReservationStatus status) { this.status = status; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUserFullName() { return userFullName; }
    public void setUserFullName(String userFullName) { this.userFullName = userFullName; }
    public Long getWorkspaceId() { return workspaceId; }
    public void setWorkspaceId(Long workspaceId) { this.workspaceId = workspaceId; }
    public String getWorkspaceName() { return workspaceName; }
    public void setWorkspaceName(String workspaceName) { this.workspaceName = workspaceName; }
    public String getBuildingName() { return buildingName; }
    public void setBuildingName(String buildingName) { this.buildingName = buildingName; }
}
