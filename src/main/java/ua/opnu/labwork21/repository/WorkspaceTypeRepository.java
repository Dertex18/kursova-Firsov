package main.java.ua.opnu.labwork21.repository;

import ua.opnu.labwork21.entity.WorkspaceType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkspaceTypeRepository extends JpaRepository<WorkspaceType, Long> {
}
