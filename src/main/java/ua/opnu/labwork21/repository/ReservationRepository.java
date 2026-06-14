package main.java.ua.opnu.labwork21.repository;

import ua.opnu.labwork21.entity.Reservation;
import ua.opnu.labwork21.entity.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByStatus(ReservationStatus status);
    List<Reservation> findByUserId(Long userId);
    List<Reservation> findByWorkspaceId(Long workspaceId);
    List<Reservation> findByBuildingId(Long buildingId);
}
