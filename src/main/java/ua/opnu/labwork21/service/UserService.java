package main.java.ua.opnu.labwork21.service;

import ua.opnu.labwork21.dto.*;
import ua.opnu.labwork21.entity.User;
import ua.opnu.labwork21.exception.EntityNotFoundException;
import ua.opnu.labwork21.repository.ReservationRepository;
import ua.opnu.labwork21.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final ReservationRepository reservationRepository;

    public UserService(UserRepository userRepository, ReservationRepository reservationRepository) {
        this.userRepository = userRepository;
        this.reservationRepository = reservationRepository;
    }

    public List<UserResponseDto> findAll() {
        return userRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public UserResponseDto findById(Long id) {
        return toDto(getOrThrow(id));
    }

    public UserResponseDto save(UserRequestDto dto) {
        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        return toDto(userRepository.save(user));
    }

    public UserResponseDto update(Long id, UserRequestDto dto) {
        User existing = getOrThrow(id);
        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        existing.setEmail(dto.getEmail());
        existing.setPhone(dto.getPhone());
        return toDto(userRepository.save(existing));
    }

    public void delete(Long id) {
        getOrThrow(id);
        userRepository.deleteById(id);
    }

    public List<ReservationResponseDto> getUserReservations(Long id) {
        getOrThrow(id);
        return reservationRepository.findByUserId(id).stream()
                .map(r -> {
                    ReservationResponseDto dto = new ReservationResponseDto();
                    dto.setId(r.getId());
                    dto.setStartTime(r.getStartTime());
                    dto.setEndTime(r.getEndTime());
                    dto.setStatus(r.getStatus());
                    dto.setUserId(r.getUser().getId());
                    dto.setUserFullName(r.getUser().getFirstName() + " " + r.getUser().getLastName());
                    dto.setWorkspaceId(r.getWorkspace().getId());
                    dto.setWorkspaceName(r.getWorkspace().getName());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    private User getOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User", id));
    }

    private UserResponseDto toDto(User u) {
        return new UserResponseDto(u.getId(), u.getFirstName(), u.getLastName(), u.getEmail(), u.getPhone());
    }
}
