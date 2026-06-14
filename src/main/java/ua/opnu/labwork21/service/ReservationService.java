package main.java.ua.opnu.labwork21.service;

import ua.opnu.labwork21.dto.*;
import ua.opnu.labwork21.entity.*;
import ua.opnu.labwork21.exception.EntityNotFoundException;
import ua.opnu.labwork21.exception.ValidationException;
import ua.opnu.labwork21.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final WorkspaceRepository workspaceRepository;

    public ReservationService(ReservationRepository reservationRepository,
                              UserRepository userRepository,
                              WorkspaceRepository workspaceRepository) {
        this.reservationRepository = reservationRepository;
        this.userRepository = userRepository;
        this.workspaceRepository = workspaceRepository;
    }

    public List<ReservationResponseDto> findAll() {
        return reservationRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public ReservationResponseDto findById(Long id) {
        return toDto(getOrThrow(id));
    }

    public ReservationResponseDto save(ReservationRequestDto dto) {
        if (!dto.getEndTime().isAfter(dto.getStartTime())) {
            throw new ValidationException("Час завершення повинен бути пізніше часу початку");
        }
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new EntityNotFoundException("User", dto.getUserId()));
        Workspace workspace = workspaceRepository.findById(dto.getWorkspaceId())
                .orElseThrow(() -> new EntityNotFoundException("Workspace", dto.getWorkspaceId()));

        Reservation reservation = new Reservation();
        reservation.setStartTime(dto.getStartTime());
        reservation.setEndTime(dto.getEndTime());
        reservation.setStatus(dto.getStatus());
        reservation.setUser(user);
        reservation.setWorkspace(workspace);
        reservation.setBuilding(workspace.getBuilding());
        return toDto(reservationRepository.save(reservation));
    }

    public ReservationResponseDto update(Long id, ReservationRequestDto dto) {
        if (!dto.getEndTime().isAfter(dto.getStartTime())) {
            throw new ValidationException("Час завершення повинен бути пізніше часу початку");
        }
        Reservation existing = getOrThrow(id);
        existing.setStartTime(dto.getStartTime());
        existing.setEndTime(dto.getEndTime());
        existing.setStatus(dto.getStatus());
        return toDto(reservationRepository.save(existing));
    }

    public void delete(Long id) {
        getOrThrow(id);
        reservationRepository.deleteById(id);
    }

    public List<ReservationResponseDto> findActive() {
        return reservationRepository.findByStatus(ReservationStatus.ACTIVE)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    private Reservation getOrThrow(Long id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Reservation", id));
    }

    private ReservationResponseDto toDto(Reservation r) {
        ReservationResponseDto dto = new ReservationResponseDto();
        dto.setId(r.getId());
        dto.setStartTime(r.getStartTime());
        dto.setEndTime(r.getEndTime());
        dto.setStatus(r.getStatus());
        if (r.getUser() != null) {
            dto.setUserId(r.getUser().getId());
            dto.setUserFullName(r.getUser().getFirstName() + " " + r.getUser().getLastName());
        }
        if (r.getWorkspace() != null) {
            dto.setWorkspaceId(r.getWorkspace().getId());
            dto.setWorkspaceName(r.getWorkspace().getName());
        }
        if (r.getBuilding() != null) {
            dto.setBuildingName(r.getBuilding().getName());
        }
        return dto;
    }
}
